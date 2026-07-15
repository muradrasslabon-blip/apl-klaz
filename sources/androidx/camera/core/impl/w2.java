package androidx.camera.core.impl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class w2 implements androidx.camera.core.g1 {
    public final long b;
    public final androidx.camera.core.g1 c;

    public w2(long j, androidx.camera.core.g1 g1Var) {
        androidx.core.util.e.b("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = g1Var;
    }

    @Override // androidx.camera.core.g1
    public final long a() {
        return this.b;
    }

    @Override // androidx.camera.core.g1
    public final androidx.camera.core.f1 b(p0 p0Var) {
        androidx.camera.core.f1 f1VarB = this.c.b(p0Var);
        long j = this.b;
        return (j <= 0 || p0Var.b < j - f1VarB.a) ? f1VarB : androidx.camera.core.f1.d;
    }
}
