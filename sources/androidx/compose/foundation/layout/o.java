package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class o extends androidx.compose.ui.node.b1 {
    public final androidx.compose.ui.e a;
    public final boolean b;

    public o(androidx.compose.ui.e eVar, boolean z) {
        this.a = eVar;
        this.b = z;
    }

    @Override // androidx.compose.ui.node.b1
    public final androidx.compose.ui.q c() {
        p pVar = new p();
        pVar.o = this.a;
        pVar.p = this.b;
        return pVar;
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(androidx.compose.ui.q qVar) {
        p pVar = (p) qVar;
        pVar.o = this.a;
        pVar.p = this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        o oVar = obj instanceof o ? (o) obj : null;
        return oVar != null && kotlin.jvm.internal.n.d(this.a, oVar.a) && this.b == oVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
