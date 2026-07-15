"""Ad creation, photo upload, publishing, and account status checks."""

from __future__ import annotations

import logging
import time
from dataclasses import dataclass
from typing import Any, Dict, List, Optional, Tuple
from urllib.parse import urljoin

from bs4 import BeautifulSoup
from curl_cffi import requests as curl_requests

import config
from token_manager import Account, TokenManager

logger = logging.getLogger(__name__)


@dataclass
class PostResult:
    """Outcome of an ad posting attempt."""

    success: bool
    ad_id: Optional[str] = None
    ad_url: Optional[str] = None
    status: str = "unknown"
    message: str = ""
    published: bool = False


class AdPoster:
    """Handles Kleinanzeigen mobile API ad operations."""

    def __init__(self, token_manager: TokenManager, proxy: Optional[str] = None):
        self.token_manager = token_manager
        self.proxy = proxy
        self._session = curl_requests.Session(impersonate=config.CURL_IMPERSONATE)

    def _proxies(self) -> Optional[Dict[str, str]]:
        if not self.proxy:
            return None
        return {"http": self.proxy, "https": self.proxy}

    def _request(
        self,
        method: str,
        url: str,
        account: Account,
        *,
        json_body: Optional[Dict[str, Any]] = None,
        data: Optional[Any] = None,
        files: Optional[Any] = None,
        extra_headers: Optional[Dict[str, str]] = None,
    ) -> curl_requests.Response:
        headers = self.token_manager.auth_headers(account)
        if extra_headers:
            headers.update(extra_headers)
        if files:
            headers.pop("Content-Type", None)

        last_exc: Optional[Exception] = None
        for attempt in range(1, config.MAX_RETRIES + 1):
            try:
                response = self._session.request(
                    method,
                    url,
                    headers=headers,
                    json=json_body,
                    data=data,
                    files=files,
                    proxies=self._proxies(),
                    timeout=config.REQUEST_TIMEOUT,
                )
                return response
            except Exception as exc:
                last_exc = exc
                logger.warning(
                    "Request %s %s attempt %d/%d failed: %s",
                    method,
                    url,
                    attempt,
                    config.MAX_RETRIES,
                    exc,
                )
                if attempt < config.MAX_RETRIES:
                    time.sleep(config.RETRY_DELAY_SECONDS)

        raise RuntimeError(f"Request failed after {config.MAX_RETRIES} retries: {last_exc}")

    def _resolve_urls(self, path: str) -> List[str]:
        """Build absolute URLs, handling full URLs and relative paths."""
        if path.startswith("http"):
            return [path]

        bases = [config.API_BASE_URL, f"{config.WEB_BASE_URL}/"]
        urls: List[str] = []
        for base in bases:
            url = urljoin(base, path.lstrip("/"))
            if url not in urls:
                urls.append(url)
        return urls

    def create_ad(
        self,
        account: Account,
        payload: Dict[str, Any],
    ) -> Tuple[Optional[str], str, bool]:
        """
        POST ad payload to api/ads (with fallback paths).

        Returns (ad_id, raw_status, is_draft).
        """
        for path in config.AD_CREATE_PATHS:
            for url in self._resolve_urls(path):
                try:
                    logger.info("Creating ad for %s via %s", account.name, url)
                    response = self._request("POST", url, account, json_body=payload)

                    if response.status_code == 404:
                        logger.warning("Endpoint not found: %s", url)
                        continue

                    if response.status_code not in (200, 201):
                        logger.warning(
                            "Create ad failed at %s: HTTP %s – %s",
                            url,
                            response.status_code,
                            response.text[:300],
                        )
                        continue

                    data = response.json()
                    ad_id = (
                        data.get("id")
                        or data.get("adId")
                        or data.get("ad_id")
                    )
                    status = str(
                        data.get("status")
                        or data.get("ad-status")
                        or data.get("adStatus")
                        or "created"
                    ).lower()
                    is_draft = status in ("draft", "paused", "inactive", "pending")

                    if ad_id:
                        logger.info(
                            "Ad created for %s: id=%s status=%s",
                            account.name,
                            ad_id,
                            status,
                        )
                        return str(ad_id), status, is_draft

                    logger.warning("Create response missing ad id at %s: %s", url, data)
                except Exception as exc:
                    logger.warning("Create ad error at %s: %s", url, exc)

        return None, "failed", False

    def upload_photo(
        self,
        account: Account,
        image_bytes: bytes,
        filename: str = "photo.jpg",
    ) -> Optional[str]:
        """Upload a single image via api/upload/cdnupload."""
        for base_url in self._resolve_urls(config.AD_UPLOAD_PATH):
            try:
                files = {"file": (filename, image_bytes, "image/jpeg")}
                response = self._request(
                    "POST",
                    base_url,
                    account,
                    files=files,
                )
                if response.status_code in (200, 201):
                    data = response.json()
                    url = (
                        data.get("url")
                        or data.get("imageUrl")
                        or data.get("link")
                    )
                    if url:
                        logger.info("Photo uploaded: %s", url)
                        return str(url)
            except Exception as exc:
                logger.warning("Photo upload failed at %s: %s", base_url, exc)
        return None

    def publish_ad(self, account: Account, ad_id: str) -> bool:
        """Activate a draft ad via api/publish-ad/{adId}."""
        path = config.AD_PUBLISH_PATH_TEMPLATE.format(ad_id=ad_id)
        for url in self._resolve_urls(path):
            try:
                logger.info("Publishing ad %s for %s via %s", ad_id, account.name, url)
                response = self._request("POST", url, account, json_body={})

                if response.status_code in (200, 201, 204):
                    logger.info("Ad %s published for %s", ad_id, account.name)
                    return True

                logger.warning(
                    "Publish failed at %s: HTTP %s – %s",
                    url,
                    response.status_code,
                    response.text[:200],
                )
            except Exception as exc:
                logger.warning("Publish error at %s: %s", url, exc)
        return False

    def post_ad(
        self,
        account: Account,
        payload: Dict[str, Any],
    ) -> PostResult:
        """Full workflow: create ad, publish draft if needed."""
        ad_id, status, is_draft = self.create_ad(account, payload)

        if not ad_id:
            return PostResult(
                success=False,
                status="create_failed",
                message="Could not create ad on any endpoint",
            )

        ad_url = f"{config.WEB_BASE_URL}/s-anzeige/{ad_id}"
        published = not is_draft

        if is_draft:
            published = self.publish_ad(account, ad_id)
            status = "active" if published else "draft"

        return PostResult(
            success=True,
            ad_id=ad_id,
            ad_url=ad_url,
            status=status,
            message="Ad posted successfully" if published else "Ad created as draft",
            published=published,
        )

    def check_account_status(self, account: Account) -> str:
        """
        Check account health by loading the profile page with session cookies.

        Returns one of: active, banned, restricted, login_required, unknown.
        """
        cookie_header = "; ".join(
            f"{k}={v}" for k, v in account.cookies.items()
        )
        headers = {
            "User-Agent": config.ANDROID_USER_AGENT,
            "Accept": "text/html,application/xhtml+xml",
            "Accept-Language": "de-DE,de;q=0.9",
            "Cookie": cookie_header,
        }
        if account.access_token:
            headers["Authorization"] = f"Bearer {account.access_token}"

        try:
            response = self._session.get(
                config.PROFILE_URL,
                headers=headers,
                proxies=self._proxies(),
                timeout=config.REQUEST_TIMEOUT,
                allow_redirects=True,
            )
            final_url = str(response.url).lower()
            html = response.text.lower()

            for marker in config.LOGIN_REDIRECT_MARKERS:
                if marker in final_url:
                    return "login_required"

            if response.status_code in (401, 403):
                return "restricted"

            if any(
                phrase in html
                for phrase in ("gesperrt", "blockiert", "blocked", "gesperrter")
            ):
                return "banned"

            if any(
                phrase in html
                for phrase in ("eingeschr", "restricted", "limit")
            ):
                return "restricted"

            soup = BeautifulSoup(response.text, "html.parser")
            profile_indicators = (
                "mein profil",
                "meine anzeigen",
                "einprofil",
                "user-profile",
            )
            page_text = soup.get_text(" ", strip=True).lower()
            if any(indicator in page_text or indicator in html for indicator in profile_indicators):
                return "active"

            if response.status_code == 200:
                return "active"

            return "unknown"

        except Exception as exc:
            logger.error("Account status check failed for %s: %s", account.name, exc)
            return "unknown"
