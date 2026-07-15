package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 implements d3 {
    public final d3 a;
    public final d3 b;

    public v2(d3 d3Var, d3 d3Var2) {
        this.a = d3Var;
        this.b = d3Var2;
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int a(androidx.compose.ui.unit.c cVar) {
        return Math.max(this.a.a(cVar), this.b.a(cVar));
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int b(androidx.compose.ui.unit.c cVar, androidx.compose.ui.unit.m mVar) {
        return Math.max(this.a.b(cVar, mVar), this.b.b(cVar, mVar));
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int c(androidx.compose.ui.unit.c cVar) {
        return Math.max(this.a.c(cVar), this.b.c(cVar));
    }

    @Override // androidx.compose.foundation.layout.d3
    public final int d(androidx.compose.ui.unit.c cVar, androidx.compose.ui.unit.m mVar) {
        return Math.max(this.a.d(cVar, mVar), this.b.d(cVar, mVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return kotlin.jvm.internal.n.d(v2Var.a, this.a) && kotlin.jvm.internal.n.d(v2Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
