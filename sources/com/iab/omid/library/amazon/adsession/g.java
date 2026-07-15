package com.iab.omid.library.amazon.adsession;

import com.amazon.device.ads.DTBMetricsConfiguration;

/* JADX INFO: loaded from: classes4.dex */
public enum g {
    CTV("ctv"),
    MOBILE(DTBMetricsConfiguration.APSMETRICS_LEVEL2_KEY),
    OTHER("other");

    private final String deviceCategory;

    g(String str) {
        this.deviceCategory = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.deviceCategory;
    }
}
