package com.braze.requests;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbDeviceDataRetriever;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public enum c {
    SESSION_START("ss"),
    DUST_INITIATED(ApsMetricsDataMap.APSMETRICS_FIELD_DEVICEINFO),
    CLIENT_INITIATED(ApsMetricsDataMap.APSMETRICS_FIELD_CORRELATIONID),
    UNKNOWN(DtbDeviceDataRetriever.ORIENTATION_UNKNOWN);

    public final String a;

    c(String str) {
        this.a = str;
    }
}
