package com.google.android.ads.mediationtestsuite.dataobjects;

import com.google.gson.annotations.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class CLDResponse {

    @b("ad_unit_settings")
    private List<AdUnitResponse> adUnitSettings;

    public final List a() {
        return this.adUnitSettings;
    }

    public final void b(ArrayList arrayList) {
        this.adUnitSettings = arrayList;
    }
}
