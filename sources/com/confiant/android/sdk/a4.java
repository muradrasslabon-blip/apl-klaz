package com.confiant.android.sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a4 {
    public static Object a(String str, Class cls, ArrayList arrayList, Map map, String str2) {
        arrayList.add(new i3(cls, str));
        return map.get(str2);
    }

    public static Map b(String str, String str2) {
        Map mapSingletonMap = Collections.singletonMap(str2, new d2(str));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static void c(boolean z, kotlin.collections.builders.f fVar, String str) {
        fVar.put(str, new y1(z));
    }
}
