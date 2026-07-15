package de.kleinanzeigen.liberty.ads_configuration;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.h0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public c a;
    public LinkedHashMap b;

    public final Map a(String str) {
        str.getClass();
        Map map = (Map) this.b.get(str);
        if (map != null) {
            return map;
        }
        Map map2 = (Map) this.b.get("*");
        return map2 == null ? h0.a : map2;
    }
}
