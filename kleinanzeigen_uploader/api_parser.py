"""Fetch ad data from an external parser API or generate test payloads."""

from __future__ import annotations

import base64
import logging
from typing import Any, Dict, List, Optional

import requests

import config

logger = logging.getLogger(__name__)


def download_image_as_base64(url: str, proxy: Optional[str] = None) -> Optional[str]:
    """Download an image and return its base64-encoded content."""
    proxies = None
    if proxy:
        proxies = {"http": proxy, "https": proxy}

    try:
        response = requests.get(
            url,
            proxies=proxies,
            timeout=config.REQUEST_TIMEOUT,
            headers={"User-Agent": config.ANDROID_USER_AGENT},
        )
        response.raise_for_status()
        encoded = base64.b64encode(response.content).decode("ascii")
        logger.info("Downloaded image from %s (%d bytes)", url, len(response.content))
        return encoded
    except Exception as exc:
        logger.error("Failed to download image from %s: %s", url, exc)
        return None


def fetch_from_parser_api(
    parser_url: Optional[str] = None,
    api_key: Optional[str] = None,
) -> Optional[Dict[str, Any]]:
    """
    Call an external parser API to obtain ad listing data.

    Expected response (JSON):
    {
      "title": "...",
      "description": "...",
      "price": "10",
      "priceType": "fixed",
      "categoryId": 124,
      "location": {"city": "Berlin", "postCode": "10115"},
      "condition": "used",
      "delivery": {"type": "pickup"},
      "image_url": "https://..."
    }

    Returns None when the parser is not configured or the request fails.
    """
    url = parser_url or config.PARSER_API_URL
    key = api_key or config.PARSER_API_KEY

    if not url:
        logger.debug("Parser API URL not configured, skipping external fetch")
        return None

    headers = {"User-Agent": config.ANDROID_USER_AGENT}
    if key:
        headers["Authorization"] = f"Bearer {key}"

    try:
        response = requests.get(url, headers=headers, timeout=config.REQUEST_TIMEOUT)
        response.raise_for_status()
        data = response.json()
        logger.info("Fetched ad data from parser API")
        return data
    except Exception as exc:
        logger.warning("Parser API request failed: %s", exc)
        return None


def build_ad_payload(
    proxy: Optional[str] = None,
    use_parser: bool = True,
) -> Dict[str, Any]:
    """
    Build the JSON payload for api/ads.

    Uses parser API data when available, otherwise falls back to defaults.
    Attaches up to 5 base64-encoded photos.
    """
    payload: Dict[str, Any] = dict(config.DEFAULT_AD)
    parsed = fetch_from_parser_api() if use_parser else None

    if parsed:
        for key in (
            "title",
            "description",
            "price",
            "priceType",
            "categoryId",
            "location",
            "condition",
            "delivery",
        ):
            if key in parsed:
                payload[key] = parsed[key]

    image_url = parsed.get("image_url") if parsed else None

    if not image_url:
        image_url = config.SAMPLE_IMAGE_URL

    photos: List[str] = []
    encoded = download_image_as_base64(image_url, proxy=proxy)
    if encoded:
        photos.append(encoded)

    if photos:
        payload["photos"] = photos[:5]

    return payload
