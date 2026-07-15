package androidx.compose.ui.window;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final boolean a;
    public final boolean b;
    public final e0 c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public /* synthetic */ t(int i, boolean z, boolean z2) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.a == tVar.a && this.b == tVar.b && this.c == tVar.c && this.d == tVar.d && this.e == tVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + androidx.appcompat.app.s.e((this.c.hashCode() + androidx.appcompat.app.s.e(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31, 31, this.d);
    }

    public t(boolean z, boolean z2, boolean z3) {
        e0 e0Var = e0.Inherit;
        this.a = z;
        this.b = z2;
        this.c = e0Var;
        this.d = z3;
        this.e = true;
        this.f = "";
    }
}
