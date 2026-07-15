package com.google.android.ads.mediationtestsuite.dataobjects;

import com.google.gson.annotations.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkResponse {
    private List<String> adapters;
    private Map<String, String> data;

    @b("rtb_adapters")
    private List<String> rtbAdapters;

    public NetworkResponse(Map<String, String> map, String str, boolean z) {
        this.data = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        if (z) {
            this.rtbAdapters = arrayList;
        } else {
            this.adapters = arrayList;
        }
    }

    public final String a() {
        if (d()) {
            return this.rtbAdapters.get(0);
        }
        List<String> list = this.adapters;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.adapters.get(0);
    }

    public final Map b() {
        return this.data;
    }

    public final boolean c() {
        String strA = a();
        if (strA == null) {
            return false;
        }
        return this.data != null || strA.equals(AdUnit.GOOGLE_ADAPTER_CLASS);
    }

    public final boolean d() {
        List<String> list = this.rtbAdapters;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
