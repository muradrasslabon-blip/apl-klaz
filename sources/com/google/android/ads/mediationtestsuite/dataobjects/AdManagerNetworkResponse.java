package com.google.android.ads.mediationtestsuite.dataobjects;

import com.google.gson.annotations.b;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class AdManagerNetworkResponse {

    @b("data")
    private Map<String, String> data;

    @b("format")
    private AdFormat format;

    @b("mediation_group_id")
    private List<Integer> mediationGroupIds;

    public final Map a() {
        return this.data;
    }

    public final AdFormat b() {
        return this.format;
    }

    public final List c() {
        return this.mediationGroupIds;
    }
}
