package androidx.camera.camera2.pipe;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public final List a;
    public final Map b;
    public final Map c;
    public final List d;
    public final m1 e;
    public final q0 f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i1(List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, m1 m1Var, int i) {
        int i2 = i & 2;
        kotlin.collections.h0 h0Var = kotlin.collections.h0.a;
        this(list, i2 != 0 ? h0Var : linkedHashMap, (i & 4) != 0 ? h0Var : linkedHashMap2, (i & 8) != 0 ? kotlin.collections.g0.a : arrayList, (i & 16) != 0 ? null : m1Var, (q0) null);
    }

    public final String toString() {
        String str;
        m1 m1Var = this.e;
        if (m1Var == null) {
            str = "";
        } else {
            str = ", template=" + ((Object) m1.b(m1Var.a));
        }
        StringBuilder sb = new StringBuilder("Request(streams=");
        g1.D(str, "", "", sb, this.a);
        sb.append(")@");
        sb.append(Integer.toHexString(hashCode()));
        return sb.toString();
    }

    public i1(List list, Map map, Map map2, List list2, m1 m1Var, q0 q0Var) {
        map.getClass();
        map2.getClass();
        list2.getClass();
        this.a = list;
        this.b = map;
        this.c = map2;
        this.d = list2;
        this.e = m1Var;
        this.f = q0Var;
    }
}
