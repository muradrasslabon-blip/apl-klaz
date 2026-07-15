package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends androidx.compose.ui.node.b1 {
    public final float a;
    public final boolean b;

    public t1(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    @Override // androidx.compose.ui.node.b1
    public final androidx.compose.ui.q c() {
        u1 u1Var = new u1();
        u1Var.o = this.a;
        u1Var.p = this.b;
        return u1Var;
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(androidx.compose.ui.q qVar) {
        u1 u1Var = (u1) qVar;
        u1Var.o = this.a;
        u1Var.p = this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        t1 t1Var = obj instanceof t1 ? (t1) obj : null;
        return t1Var != null && this.a == t1Var.a && this.b == t1Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }
}
