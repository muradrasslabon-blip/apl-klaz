package androidx.compose.animation;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {
    public static final f1 b = new f1(new v1((h1) null, (t1) null, (k0) null, (m1) null, (LinkedHashMap) null, 127));
    public final v1 a;

    public f1(v1 v1Var) {
        this.a = v1Var;
    }

    public final f1 a(f1 f1Var) {
        v1 v1Var = f1Var.a;
        h1 h1Var = v1Var.a;
        v1 v1Var2 = this.a;
        if (h1Var == null) {
            h1Var = v1Var2.a;
        }
        t1 t1Var = v1Var.b;
        if (t1Var == null) {
            t1Var = v1Var2.b;
        }
        k0 k0Var = v1Var.c;
        if (k0Var == null) {
            k0Var = v1Var2.c;
        }
        m1 m1Var = v1Var.d;
        if (m1Var == null) {
            m1Var = v1Var2.d;
        }
        return new f1(new v1(h1Var, t1Var, k0Var, m1Var, kotlin.collections.p0.i(v1Var2.f, v1Var.f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f1) && ((f1) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        v1 v1Var = this.a;
        h1 h1Var = v1Var.a;
        sb.append(h1Var != null ? h1Var.toString() : null);
        sb.append(",\nSlide - ");
        t1 t1Var = v1Var.b;
        sb.append(t1Var != null ? t1Var.toString() : null);
        sb.append(",\nShrink - ");
        k0 k0Var = v1Var.c;
        sb.append(k0Var != null ? k0Var.toString() : null);
        sb.append(",\nScale - ");
        m1 m1Var = v1Var.d;
        sb.append(m1Var != null ? m1Var.toString() : null);
        return sb.toString();
    }
}
