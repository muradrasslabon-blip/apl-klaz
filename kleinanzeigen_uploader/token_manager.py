"""Auth0 token refresh and account cookie loading."""

from __future__ import annotations

import json
import logging
import time
from dataclasses import dataclass, field
from pathlib import Path
from typing import Any, Dict, List, Optional

from curl_cffi import requests as curl_requests

import config

logger = logging.getLogger(__name__)


@dataclass
class Account:
    """Represents a Kleinanzeigen user account loaded from cookie export."""

    name: str
    refresh_token: str
    access_token: Optional[str] = None
    cookies: Dict[str, str] = field(default_factory=dict)
    source_file: str = ""


def _extract_cookie_value(items: List[Dict[str, Any]], name: str) -> Optional[str]:
    """Find a cookie value by name in a browser-export list."""
    for item in items:
        if isinstance(item, dict) and item.get("name") == name:
            value = item.get("value")
            if value:
                return str(value)
    return None


def _cookies_dict(items: List[Dict[str, Any]]) -> Dict[str, str]:
    """Convert browser cookie list to a simple name->value dict."""
    result: Dict[str, str] = {}
    for item in items:
        if isinstance(item, dict):
            name = item.get("name")
            value = item.get("value")
            if name and value is not None:
                result[str(name)] = str(value)
    return result


def load_accounts(accounts_dir: Optional[Path] = None) -> List[Account]:
    """
    Load all .json account files from the accounts directory.

    Supports browser cookie export format (list of cookie objects).
    """
    directory = accounts_dir or config.ACCOUNTS_DIR
    accounts: List[Account] = []

    if not directory.exists():
        logger.warning("Accounts directory does not exist: %s", directory)
        return accounts

    for path in sorted(directory.glob("*.json")):
        try:
            with open(path, encoding="utf-8") as fh:
                data = json.load(fh)

            if isinstance(data, dict) and "cookies" in data:
                items = data["cookies"]
            elif isinstance(data, list):
                items = data
            else:
                logger.warning("Unsupported format in %s, skipping", path.name)
                continue

            refresh_token = _extract_cookie_value(items, "refresh_token")
            if not refresh_token:
                logger.warning("No refresh_token in %s, skipping", path.name)
                continue

            access_token = _extract_cookie_value(items, "access_token")
            account = Account(
                name=path.stem,
                refresh_token=refresh_token,
                access_token=access_token,
                cookies=_cookies_dict(items),
                source_file=str(path),
            )
            accounts.append(account)
            logger.info("Loaded account: %s", account.name)
        except (json.JSONDecodeError, OSError) as exc:
            logger.error("Failed to load %s: %s", path.name, exc)

    return accounts


class TokenManager:
    """Obtain and cache access tokens via Auth0 refresh_token grant."""

    def __init__(self, proxy: Optional[str] = None):
        self.proxy = proxy
        self._session = curl_requests.Session(impersonate=config.CURL_IMPERSONATE)

    def _proxy_dict(self) -> Optional[Dict[str, str]]:
        if not self.proxy:
            return None
        return {"http": self.proxy, "https": self.proxy}

    def refresh_access_token(self, account: Account) -> Optional[str]:
        """
        Exchange refresh_token for a new access_token.

        Tries each configured Auth0 token URL in order.
        On failure, falls back to the access_token stored in the cookie file.
        """
        payload = {
            "grant_type": "refresh_token",
            "refresh_token": account.refresh_token,
            "client_id": config.AUTH0_CLIENT_ID,
        }

        headers = {
            "User-Agent": config.ANDROID_USER_AGENT,
            "Accept": "application/json",
            "Accept-Language": "de-DE,de;q=0.9",
            "Content-Type": "application/json",
            "Origin": config.WEB_BASE_URL,
            "Referer": f"{config.WEB_BASE_URL}/",
        }

        for token_url in config.AUTH0_TOKEN_URLS:
            try:
                logger.info(
                    "Refreshing token for %s via %s", account.name, token_url
                )
                response = self._session.post(
                    token_url,
                    json=payload,
                    headers=headers,
                    proxies=self._proxy_dict(),
                    timeout=config.REQUEST_TIMEOUT,
                )

                if response.status_code == 200:
                    data = response.json()
                    access_token = data.get("access_token")
                    if access_token:
                        account.access_token = access_token
                        if data.get("refresh_token"):
                            account.refresh_token = data["refresh_token"]
                        logger.info("Token refreshed for %s", account.name)
                        return access_token

                    logger.warning(
                        "Token response missing access_token for %s", account.name
                    )
                else:
                    logger.warning(
                        "Token refresh failed for %s at %s: HTTP %s – %s",
                        account.name,
                        token_url,
                        response.status_code,
                        response.text[:200],
                    )
            except Exception as exc:
                logger.warning(
                    "Token refresh error for %s at %s: %s",
                    account.name,
                    token_url,
                    exc,
                )

            time.sleep(config.RETRY_DELAY_SECONDS)

        # Fallback to stored access_token
        if account.access_token:
            logger.info(
                "Using stored access_token fallback for %s", account.name
            )
            return account.access_token

        logger.error("Could not obtain access_token for %s", account.name)
        return None

    def auth_headers(self, account: Account) -> Dict[str, str]:
        """Build request headers including Bearer authorization."""
        headers = dict(config.DEFAULT_HEADERS)
        if account.access_token:
            headers["Authorization"] = f"Bearer {account.access_token}"
        return headers
