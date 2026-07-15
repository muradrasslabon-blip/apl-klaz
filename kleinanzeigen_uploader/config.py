"""Central configuration for the Kleinanzeigen uploader."""

import os
from pathlib import Path

from dotenv import load_dotenv

load_dotenv()

# --- Paths ---
BASE_DIR = Path(__file__).resolve().parent
ACCOUNTS_DIR = BASE_DIR / "accounts"
PROXIES_FILE = BASE_DIR / "proxies.txt"

# --- Auth0 ---
AUTH0_CLIENT_ID = os.getenv(
    "AUTH0_CLIENT_ID", "uV5j90myVPc2XzEOFuWUD2At17OACEGQ"
)
AUTH0_TOKEN_URLS = [
    "https://login.kleinanzeigen.de/oauth/token",
    "https://kleinanzeigen.eu.auth0.com/oauth/token",
]

# --- API endpoints ---
API_BASE_URL = os.getenv("API_BASE_URL", "https://api.kleinanzeigen.de/")
WEB_BASE_URL = "https://www.kleinanzeigen.de"

# Primary and fallback paths for ad creation
AD_CREATE_PATHS = [
    "api/ads",
    "api/v2/ads",
    f"{WEB_BASE_URL}/api/ads",
]

AD_PUBLISH_PATH_TEMPLATE = "api/publish-ad/{ad_id}"
AD_UPLOAD_PATH = "api/upload/cdnupload"

# --- HTTP / TLS ---
CURL_IMPERSONATE = os.getenv("CURL_IMPERSONATE", "chrome120")
REQUEST_TIMEOUT = int(os.getenv("REQUEST_TIMEOUT", "30"))
MAX_RETRIES = int(os.getenv("MAX_RETRIES", "3"))
RETRY_DELAY_SECONDS = float(os.getenv("RETRY_DELAY_SECONDS", "2.0"))

# Android app fingerprint (version from APK manifest)
APP_VERSION = "2026.20.1"
ANDROID_USER_AGENT = os.getenv(
    "ANDROID_USER_AGENT",
    f"Kleinanzeigen/{APP_VERSION} (Android 14; Pixel 7)",
)

DEFAULT_HEADERS = {
    "User-Agent": ANDROID_USER_AGENT,
    "Accept": "application/json",
    "Accept-Language": "de-DE,de;q=0.9,en;q=0.8",
    "Accept-Encoding": "gzip, deflate, br",
    "Origin": WEB_BASE_URL,
    "Referer": f"{WEB_BASE_URL}/",
    "Content-Type": "application/json",
}

# --- Ad defaults (used when no external parser is configured) ---
DEFAULT_AD = {
    "title": "Testartikel – Automatisierung",
    "description": (
        "Dies ist ein Testangebot zur Überprüfung des Upload-Workflows. "
        "Bitte nicht ernst nehmen."
    ),
    "price": "10",
    "priceType": "fixed",
    "categoryId": 124,
    "location": {"city": "Berlin", "postCode": "10115"},
    "condition": "used",
    "delivery": {"type": "pickup"},
}

# Sample image URL for test uploads (small placeholder)
SAMPLE_IMAGE_URL = os.getenv(
    "SAMPLE_IMAGE_URL",
    "https://via.placeholder.com/400x300.png?text=Test",
)

# --- External parser API (optional) ---
PARSER_API_URL = os.getenv("PARSER_API_URL", "")
PARSER_API_KEY = os.getenv("PARSER_API_KEY", "")

# --- Profile check ---
PROFILE_URL = f"{WEB_BASE_URL}/m-einprofil.html"
LOGIN_REDIRECT_MARKERS = ("m-einloggen", "login", "anmeldung")

# --- Logging ---
LOG_LEVEL = os.getenv("LOG_LEVEL", "INFO")
LOG_FORMAT = "%(asctime)s [%(levelname)s] %(name)s: %(message)s"
