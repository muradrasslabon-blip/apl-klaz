package androidx.compose.animation;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 {
    public final h1 a;
    public final t1 b;
    public final k0 c;
    public final m1 d;
    public final boolean e;
    public final Map f;

    public /* synthetic */ v1(h1 h1Var, t1 t1Var, k0 k0Var, m1 m1Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : h1Var, (i & 2) != 0 ? null : t1Var, (i & 4) != 0 ? null : k0Var, (i & 8) != 0 ? null : m1Var, (i & 32) == 0, (i & 64) != 0 ? kotlin.collections.h0.a : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return kotlin.jvm.internal.n.d(this.a, v1Var.a) && kotlin.jvm.internal.n.d(this.b, v1Var.b) && kotlin.jvm.internal.n.d(this.c, v1Var.c) && kotlin.jvm.internal.n.d(this.d, v1Var.d) && this.e == v1Var.e && kotlin.jvm.internal.n.d(this.f, v1Var.f);
    }

    public final int hashCode() {
        h1 h1Var = this.a;
        int iHashCode = (h1Var == null ? 0 : h1Var.hashCode()) * 31;
        t1 t1Var = this.b;
        int iHashCode2 = (iHashCode + (t1Var == null ? 0 : t1Var.hashCode())) * 31;
        k0 k0Var = this.c;
        int iHashCode3 = (iHashCode2 + (k0Var == null ? 0 : k0Var.hashCode())) * 31;
        m1 m1Var = this.d;
        return this.f.hashCode() + androidx.appcompat.app.s.e((iHashCode3 + (m1Var != null ? m1Var.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f + ')';
    }

    public v1(h1 h1Var, t1 t1Var, k0 k0Var, m1 m1Var, boolean z, Map map) {
        this.a = h1Var;
        this.b = t1Var;
        this.c = k0Var;
        this.d = m1Var;
        this.e = z;
        this.f = map;
    }
}
