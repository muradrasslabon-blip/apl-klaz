package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends androidx.compose.ui.node.b1 {
    public final androidx.compose.ui.d a;

    public d1(androidx.compose.ui.d dVar) {
        this.a = dVar;
    }

    @Override // androidx.compose.ui.node.b1
    public final androidx.compose.ui.q c() {
        e1 e1Var = new e1();
        e1Var.o = this.a;
        return e1Var;
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(androidx.compose.ui.q qVar) {
        ((e1) qVar).o = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d1 d1Var = obj instanceof d1 ? (d1) obj : null;
        if (d1Var == null) {
            return false;
        }
        return this.a.equals(d1Var.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
