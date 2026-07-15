package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements v1 {
    public final v1 a;
    public final long b;

    public v0(v1 v1Var, long j) {
        this.a = v1Var;
        this.b = j;
    }

    @Override // androidx.compose.animation.core.v1
    public final boolean a() {
        return this.a.a();
    }

    @Override // androidx.compose.animation.core.v1
    public final long b(o oVar, o oVar2, o oVar3) {
        return this.a.b(oVar, oVar2, oVar3) + this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return v0Var.b == this.b && kotlin.jvm.internal.n.d(v0Var.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // androidx.compose.animation.core.v1
    public final o r(long j, o oVar, o oVar2, o oVar3) {
        long j2 = this.b;
        return j < j2 ? oVar3 : this.a.r(j - j2, oVar, oVar2, oVar3);
    }

    @Override // androidx.compose.animation.core.v1
    public final o x(long j, o oVar, o oVar2, o oVar3) {
        long j2 = this.b;
        return j < j2 ? oVar : this.a.x(j - j2, oVar, oVar2, oVar3);
    }
}
