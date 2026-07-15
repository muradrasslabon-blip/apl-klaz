package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public final h0 a;
    public final g0 b;

    public i0() {
        this(null, new g0());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.n.d(this.b, i0Var.b) && kotlin.jvm.internal.n.d(this.a, i0Var.a);
    }

    public final int hashCode() {
        h0 h0Var = this.a;
        int iHashCode = (h0Var != null ? h0Var.hashCode() : 0) * 31;
        g0 g0Var = this.b;
        return iHashCode + (g0Var != null ? g0Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ')';
    }

    public i0(h0 h0Var, g0 g0Var) {
        this.a = h0Var;
        this.b = g0Var;
    }
}
