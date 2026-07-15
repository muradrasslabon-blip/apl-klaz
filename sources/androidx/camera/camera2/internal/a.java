package androidx.camera.camera2.internal;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.a0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.v;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final LinkedHashMap a;
    public static final LinkedHashMap b;

    static {
        a0 a0Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        b = linkedHashMap2;
        a0 a0Var2 = a0.d;
        linkedHashMap.put(1L, a0Var2);
        linkedHashMap2.put(a0Var2, v.c(1L));
        linkedHashMap.put(2L, a0.e);
        linkedHashMap2.put(linkedHashMap.get(2L), v.c(2L));
        a0 a0Var3 = a0.f;
        linkedHashMap.put(4L, a0Var3);
        linkedHashMap2.put(a0Var3, v.c(4L));
        a0 a0Var4 = a0.g;
        linkedHashMap.put(8L, a0Var4);
        linkedHashMap2.put(a0Var4, v.c(8L));
        List listH = w.h(64L, 128L, 16L, 32L);
        Iterator it = listH.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            a0Var = a0.h;
            if (!zHasNext) {
                break;
            }
            a.put(Long.valueOf(((Number) it.next()).longValue()), a0Var);
        }
        b.put(a0Var, listH);
        List listH2 = w.h(1024L, 2048L, 256L, 512L);
        Iterator it2 = listH2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            a0 a0Var5 = a0.i;
            if (!zHasNext2) {
                b.put(a0Var5, listH2);
                return;
            } else {
                a.put(Long.valueOf(((Number) it2.next()).longValue()), a0Var5);
            }
        }
    }

    public static Long a(a0 a0Var, DynamicRangeProfiles dynamicRangeProfiles) {
        a0Var.getClass();
        dynamicRangeProfiles.getClass();
        List list = (List) b.get(a0Var);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        supportedProfiles.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (supportedProfiles.contains(Long.valueOf(jLongValue))) {
                return Long.valueOf(jLongValue);
            }
        }
        return null;
    }
}
