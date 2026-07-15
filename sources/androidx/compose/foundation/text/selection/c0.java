package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public final b0 a;
    public final b0 b;
    public final boolean c;

    public c0(b0 b0Var, b0 b0Var2, boolean z) {
        this.a = b0Var;
        this.b = b0Var2;
        this.c = z;
    }

    public static c0 a(c0 c0Var, b0 b0Var, b0 b0Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            b0Var = c0Var.a;
        }
        if ((i & 2) != 0) {
            b0Var2 = c0Var.b;
        }
        if ((i & 4) != 0) {
            z = c0Var.c;
        }
        c0Var.getClass();
        return new c0(b0Var, b0Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.n.d(this.a, c0Var.a) && kotlin.jvm.internal.n.d(this.b, c0Var.b) && this.c == c0Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", handlesCrossed=");
        return androidx.appcompat.app.s.x(sb, this.c, ')');
    }
}
