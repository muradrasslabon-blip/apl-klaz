package com.google.android.ads.mediationtestsuite.utils.logging;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public enum d {
    FAILING("failing_ad_units"),
    WORKING("working_ad_units"),
    YIELD_GROUPS("yield_groups"),
    AD_UNIT_MAPPINGS("ad_unit_mappings"),
    SEARCH("search_ad_units");

    final String name;

    d(String str) {
        this.name = str;
    }
}
