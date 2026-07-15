package de.kleinanzeigen.liberty.cache;

import de.kleinanzeigen.liberty.ads_configuration.c;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.c0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a(c cVar, String str) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = a;
        if (concurrentHashMap2.get(cVar) == null) {
            ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
            concurrentHashMap3.put(str, 1);
            concurrentHashMap2.put(cVar, concurrentHashMap3);
        } else {
            ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) concurrentHashMap2.get(cVar);
            if (concurrentHashMap4 == null || concurrentHashMap4.contains(str) || (concurrentHashMap = (ConcurrentHashMap) concurrentHashMap2.get(cVar)) == null) {
                return;
            }
        }
    }

    public static String b(c cVar, String str) {
        cVar.getClass();
        str.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a.get(cVar);
        if (concurrentHashMap != null) {
            Integer num = (Integer) concurrentHashMap.get(str);
            String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
            if (strValueOf != null) {
                return strValueOf;
            }
        }
        a(cVar, str);
        return "1";
    }

    public static void c(c cVar, String str) {
        c0 c0Var;
        cVar.getClass();
        str.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a.get(cVar);
        if (concurrentHashMap != null) {
            Integer num = (Integer) concurrentHashMap.get(str);
            if (num != null) {
                concurrentHashMap.put(str, Integer.valueOf(num.intValue() + 1));
                c0Var = c0.a;
            } else {
                c0Var = null;
            }
            if (c0Var != null) {
                return;
            }
        }
        a(cVar, str);
    }
}
