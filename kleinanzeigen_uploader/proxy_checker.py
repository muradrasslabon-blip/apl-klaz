"""Proxy loading, validation, and geolocation checks."""

from __future__ import annotations

import logging
from dataclasses import dataclass
from pathlib import Path
from typing import List, Optional, Tuple

from curl_cffi import requests as curl_requests

import config

logger = logging.getLogger(__name__)


@dataclass
class ProxyInfo:
    """Parsed residential proxy entry."""

    host: str
    port: str
    username: str
    password: str

    @property
    def url(self) -> str:
        return (
            f"http://{self.username}:{self.password}@{self.host}:{self.port}"
        )

    def __str__(self) -> str:
        return f"{self.host}:{self.port}"


def parse_proxy_line(line: str) -> Optional[ProxyInfo]:
    """Parse ip:port:login:password format."""
    line = line.strip()
    if not line or line.startswith("#"):
        return None

    parts = line.split(":")
    if len(parts) < 4:
        logger.warning("Invalid proxy format (expected ip:port:login:password): %s", line)
        return None

    host, port, username = parts[0], parts[1], parts[2]
    password = ":".join(parts[3:])  # password may contain colons
    return ProxyInfo(host=host, port=port, username=username, password=password)


def read_proxies_file(path: Optional[Path] = None) -> List[ProxyInfo]:
    """Read all valid proxy lines from the proxies file."""
    proxy_path = path or config.PROXIES_FILE
    if not proxy_path.exists():
        logger.error("Proxies file not found: %s", proxy_path)
        return []

    proxies: List[ProxyInfo] = []
    with open(proxy_path, encoding="utf-8") as fh:
        for line in fh:
            proxy = parse_proxy_line(line)
            if proxy:
                proxies.append(proxy)
    return proxies


def pop_next_proxy(path: Optional[Path] = None) -> Optional[ProxyInfo]:
    """
    Take the first proxy from the file and remove it to prevent reuse.

    Returns None when no proxies remain.
    """
    proxy_path = path or config.PROXIES_FILE
    proxies = read_proxies_file(proxy_path)

    if not proxies:
        logger.error("No proxies available in %s", proxy_path)
        return None

    selected = proxies[0]
    remaining = proxies[1:]

    with open(proxy_path, "w", encoding="utf-8") as fh:
        for proxy in remaining:
            fh.write(
                f"{proxy.host}:{proxy.port}:{proxy.username}:{proxy.password}\n"
            )

    logger.info(
        "Selected proxy %s (%d remaining)", selected, len(remaining)
    )
    return selected


def check_proxy(
    proxy: ProxyInfo,
    test_url: str = "https://httpbin.org/ip",
) -> Tuple[bool, Optional[str], Optional[str]]:
    """
    Verify proxy connectivity and return (ok, ip, country).

    Uses a lightweight IP check endpoint.
    """
    proxies = {"http": proxy.url, "https": proxy.url}
    session = curl_requests.Session(impersonate=config.CURL_IMPERSONATE)

    try:
        response = session.get(
            test_url,
            proxies=proxies,
            timeout=config.REQUEST_TIMEOUT,
        )
        if response.status_code != 200:
            logger.warning(
                "Proxy %s check failed: HTTP %s", proxy, response.status_code
            )
            return False, None, None

        ip = None
        country = None

        try:
            data = response.json()
            ip = data.get("origin") or data.get("ip")
        except Exception:
            ip = response.text.strip()[:64]

        # Optional geolocation lookup
        if ip:
            try:
                geo_resp = session.get(
                    f"https://ipapi.co/{ip}/json/",
                    timeout=config.REQUEST_TIMEOUT,
                )
                if geo_resp.status_code == 200:
                    geo = geo_resp.json()
                    country = geo.get("country_name") or geo.get("country")
            except Exception:
                pass

        logger.info("Proxy %s OK – IP: %s, Country: %s", proxy, ip, country)
        return True, ip, country

    except Exception as exc:
        logger.error("Proxy %s unreachable: %s", proxy, exc)
        return False, None, None
