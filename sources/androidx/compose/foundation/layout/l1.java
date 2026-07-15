package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements e2 {
    public final d3 b;
    public final androidx.compose.ui.unit.c c;

    public l1(d3 d3Var, androidx.compose.ui.unit.c cVar) {
        this.b = d3Var;
        this.c = cVar;
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float a() {
        d3 d3Var = this.b;
        androidx.compose.ui.unit.c cVar = this.c;
        return cVar.v0(d3Var.c(cVar));
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float b(androidx.compose.ui.unit.m mVar) {
        d3 d3Var = this.b;
        androidx.compose.ui.unit.c cVar = this.c;
        return cVar.v0(d3Var.d(cVar, mVar));
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float c(androidx.compose.ui.unit.m mVar) {
        d3 d3Var = this.b;
        androidx.compose.ui.unit.c cVar = this.c;
        return cVar.v0(d3Var.b(cVar, mVar));
    }

    @Override // androidx.compose.foundation.layout.e2
    public final float d() {
        d3 d3Var = this.b;
        androidx.compose.ui.unit.c cVar = this.c;
        return cVar.v0(d3Var.a(cVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return kotlin.jvm.internal.n.d(this.b, l1Var.b) && kotlin.jvm.internal.n.d(this.c, l1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.b + ", density=" + this.c + ')';
    }
}
