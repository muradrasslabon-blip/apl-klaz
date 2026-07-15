package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements d3 {
    public final d3 a;
    public final d3 b;

    public l0(d3 d3Var, d3 d3Var2) {
        this.a = d3Var;
        this.b = d3Var2;
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int a(androidx.compose.ui.unit.c cVar) {
        int iA = this.a.a(cVar) - this.b.a(cVar);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int b(androidx.compose.ui.unit.c cVar, androidx.compose.ui.unit.m mVar) {
        int iB = this.a.b(cVar, mVar) - this.b.b(cVar, mVar);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int c(androidx.compose.ui.unit.c cVar) {
        int iC = this.a.c(cVar) - this.b.c(cVar);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int d(androidx.compose.ui.unit.c cVar, androidx.compose.ui.unit.m mVar) {
        int iD = this.a.d(cVar, mVar) - this.b.d(cVar, mVar);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return kotlin.jvm.internal.n.d(l0Var.a, this.a) && kotlin.jvm.internal.n.d(l0Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
