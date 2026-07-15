package androidx.compose.material3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n6 {
    public final androidx.compose.ui.window.e0 a = androidx.compose.ui.window.e0.Inherit;
    public final boolean b = true;
    public final boolean c = true;

    public n6() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n6)) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return this.a == n6Var.a && this.c == n6Var.c && this.b == n6Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.appcompat.app.s.e(this.a.hashCode() * 31, 29791, this.b);
    }

    public n6(int i) {
    }
}
