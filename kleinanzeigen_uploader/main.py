#!/usr/bin/env python3
"""
Kleinanzeigen Ad Uploader – orchestration entry point.

Processes all accounts in accounts/, rotates proxies, refreshes tokens,
posts ads, and prints a summary report.
"""

from __future__ import annotations

import logging
import sys
from dataclasses import dataclass
from typing import List, Optional

import config
from ad_poster import AdPoster, PostResult
from api_parser import build_ad_payload
from proxy_checker import check_proxy, pop_next_proxy
from token_manager import Account, TokenManager, load_accounts

logger = logging.getLogger("kleinanzeigen_uploader")


@dataclass
class AccountReport:
    """Summary row for a single processed account."""

    account: str
    proxy: str
    token_ok: bool
    post_result: Optional[PostResult]
    account_status: str


def setup_logging() -> None:
    logging.basicConfig(
        level=getattr(logging, config.LOG_LEVEL.upper(), logging.INFO),
        format=config.LOG_FORMAT,
    )


def print_summary_table(reports: List[AccountReport]) -> None:
    """Print a formatted summary table to stdout."""
    headers = ("Account", "Proxy", "Token", "Ad Posted", "Ad ID", "Ad URL", "Account Status")
    rows = []
    for r in reports:
        posted = "Yes" if r.post_result and r.post_result.success else "No"
        ad_id = r.post_result.ad_id if r.post_result else "-"
        ad_url = r.post_result.ad_url if r.post_result else "-"
        rows.append(
            (
                r.account,
                r.proxy,
                "OK" if r.token_ok else "FAIL",
                posted,
                ad_id,
                ad_url,
                r.account_status,
            )
        )

    col_widths = [
        max(len(str(row[i])) for row in ([headers] + rows))
        for i in range(len(headers))
    ]

    def fmt_row(cells):
        return " | ".join(str(c).ljust(col_widths[i]) for i, c in enumerate(cells))

    separator = "-+-".join("-" * w for w in col_widths)
    print("\n" + "=" * len(separator))
    print("SUMMARY REPORT")
    print("=" * len(separator))
    print(fmt_row(headers))
    print(separator)
    for row in rows:
        print(fmt_row(row))
    print("=" * len(separator) + "\n")


def process_account(account: Account, proxy_url: str) -> AccountReport:
    """Run the full pipeline for a single account."""
    proxy_display = proxy_url.split("@")[-1] if "@" in proxy_url else proxy_url

    token_manager = TokenManager(proxy=proxy_url)
    access_token = token_manager.refresh_access_token(account)
    token_ok = access_token is not None

    post_result: Optional[PostResult] = None
    account_status = "skipped"

    if token_ok:
        poster = AdPoster(token_manager, proxy=proxy_url)
        payload = build_ad_payload(proxy=proxy_url)
        post_result = poster.post_ad(account, payload)
        account_status = poster.check_account_status(account)
    else:
        logger.error("Skipping ad post for %s – no valid token", account.name)

    return AccountReport(
        account=account.name,
        proxy=proxy_display,
        token_ok=token_ok,
        post_result=post_result,
        account_status=account_status,
    )


def main() -> int:
    setup_logging()
    logger.info("Kleinanzeigen Ad Uploader starting")

    accounts = load_accounts()
    if not accounts:
        logger.error(
            "No accounts found in %s. Add .json cookie files and retry.",
            config.ACCOUNTS_DIR,
        )
        return 1

    reports: List[AccountReport] = []

    for account in accounts:
        proxy = pop_next_proxy()
        if proxy is None:
            logger.error(
                "No proxies left – stopping after %d account(s)", len(reports)
            )
            break

        ok, ip, country = check_proxy(proxy)
        if not ok:
            logger.warning(
                "Proxy %s failed check, skipping account %s",
                proxy,
                account.name,
            )
            reports.append(
                AccountReport(
                    account=account.name,
                    proxy=str(proxy),
                    token_ok=False,
                    post_result=None,
                    account_status="proxy_failed",
                )
            )
            continue

        logger.info(
            "Processing account %s via proxy %s (IP: %s, %s)",
            account.name,
            proxy,
            ip,
            country or "unknown",
        )

        report = process_account(account, proxy.url)
        reports.append(report)

    print_summary_table(reports)

    failed = sum(1 for r in reports if not r.token_ok or not (r.post_result and r.post_result.success))
    if failed:
        logger.warning("%d account(s) had errors", failed)
        return 2

    logger.info("All accounts processed successfully")
    return 0


if __name__ == "__main__":
    sys.exit(main())
