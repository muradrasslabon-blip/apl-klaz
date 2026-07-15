package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements i {
    public final i a;
    public final long b;

    public u0(y yVar, long j) {
        this.a = yVar;
        this.b = j;
    }

    @Override // androidx.compose.animation.core.i
    public final v1 a(t1 t1Var) {
        return new v0(this.a.a(t1Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return u0Var.b == this.b && kotlin.jvm.internal.n.d(u0Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
