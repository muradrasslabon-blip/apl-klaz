package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {
    public final r0 a;
    public final r0 b;
    public final r0 c;
    public final r0 d;

    public x0(r0 r0Var, r0 r0Var2, r0 r0Var3, r0 r0Var4) {
        this.a = r0Var;
        this.b = r0Var2;
        this.c = r0Var3;
        this.d = r0Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return kotlin.jvm.internal.n.d(this.a, x0Var.a) && kotlin.jvm.internal.n.d(this.b, x0Var.b) && kotlin.jvm.internal.n.d(this.c, x0Var.c) && kotlin.jvm.internal.n.d(this.d, x0Var.d);
    }

    public final int hashCode() {
        r0 r0Var = this.a;
        int iHashCode = (r0Var != null ? r0Var.hashCode() : 0) * 31;
        r0 r0Var2 = this.b;
        int iHashCode2 = (iHashCode + (r0Var2 != null ? r0Var2.hashCode() : 0)) * 31;
        r0 r0Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (r0Var3 != null ? r0Var3.hashCode() : 0)) * 31;
        r0 r0Var4 = this.d;
        return iHashCode3 + (r0Var4 != null ? r0Var4.hashCode() : 0);
    }

    public /* synthetic */ x0(r0 r0Var, r0 r0Var2, int i) {
        this(r0Var, (i & 2) != 0 ? null : r0Var2, null, null);
    }
}
