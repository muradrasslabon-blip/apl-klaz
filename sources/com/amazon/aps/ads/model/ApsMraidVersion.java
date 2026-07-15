package com.amazon.aps.ads.model;

import com.amazon.aps.shared.APSAnalytics;
import com.amazon.device.ads.DtbConstants;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public enum ApsMraidVersion {
    MRAID_V1(APSAnalytics.DEFAULT_SDK_VERSION),
    MRAID_V2(DtbConstants.APS_ADAPTER_VERSION_2),
    MRAID_V3("3.0");

    private String version;

    ApsMraidVersion(String str) {
        this.version = str;
    }

    public String getString() {
        return this.version;
    }
}
