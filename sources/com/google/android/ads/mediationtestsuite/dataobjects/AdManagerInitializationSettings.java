package com.google.android.ads.mediationtestsuite.dataobjects;

import com.amazon.device.ads.DTBMetricsConfiguration;
import com.google.gson.annotations.b;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class AdManagerInitializationSettings {

    @b(DTBMetricsConfiguration.CONFIG_DIR)
    private Map<String, AdManagerAdapterInitializationSettings> config;

    public final Map a() {
        return this.config;
    }
}
