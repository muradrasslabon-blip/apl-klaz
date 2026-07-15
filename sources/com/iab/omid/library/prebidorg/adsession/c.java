package com.iab.omid.library.prebidorg.adsession;

import com.amazon.device.ads.DTBMetricsConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    CTV("ctv"),
    MOBILE(DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY),
    OTHER("other");

    private final String deviceCategory;

    c(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.deviceCategory;
    }
}
