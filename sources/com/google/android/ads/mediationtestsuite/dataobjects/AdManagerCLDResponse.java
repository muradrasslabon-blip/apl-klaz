package com.google.android.ads.mediationtestsuite.dataobjects;

import com.google.gson.annotations.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class AdManagerCLDResponse {

    @b("ad_unit_settings")
    private List<AdUnitResponse> adUnitSettings;

    @b("app_id")
    private String appId;

    @b("initializer_settings")
    private AdManagerInitializationSettings initializerSettings;

    @b("status")
    private Integer status;

    @b("version")
    private String version;

    public final List a() {
        return this.adUnitSettings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.HashMap] */
    public final ArrayList b() {
        Map mapA;
        ArrayList arrayList = new ArrayList();
        AdManagerInitializationSettings adManagerInitializationSettings = this.initializerSettings;
        if (adManagerInitializationSettings != null && (mapA = adManagerInitializationSettings.a()) != null) {
            HashMap map = new HashMap();
            for (String str : mapA.keySet()) {
                for (AdManagerNetworkResponse adManagerNetworkResponse : ((AdManagerAdapterInitializationSettings) mapA.get(str)).a()) {
                    NetworkResponse networkResponse = new NetworkResponse(adManagerNetworkResponse.a(), str, false);
                    List listC = adManagerNetworkResponse.c();
                    if (listC != null) {
                        for (Integer num : new HashSet(listC)) {
                            ?? map2 = (Map) map.get(num);
                            if (map2 == 0) {
                                map2 = new HashMap();
                                map2.put(adManagerNetworkResponse.b(), new ArrayList());
                                map.put(num, map2);
                            }
                            ((List) map2.get(adManagerNetworkResponse.b())).add(networkResponse);
                        }
                    }
                }
            }
            for (Integer num2 : map.keySet()) {
                Map map3 = (Map) map.get(num2);
                for (AdFormat adFormat : map3.keySet()) {
                    arrayList.add(new YieldGroup(num2, adFormat, (List) map3.get(adFormat)));
                }
            }
        }
        return arrayList;
    }
}
