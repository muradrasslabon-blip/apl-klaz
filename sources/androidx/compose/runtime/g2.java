package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends androidx.compose.runtime.snapshots.c0 {
    public double c;

    public g2(double d, long j) {
        super(j);
        this.c = d;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void a(androidx.compose.runtime.snapshots.c0 c0Var) {
        c0Var.getClass();
        this.c = ((g2) c0Var).c;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.c0 b() {
        return c(this.a);
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.c0 c(long j) {
        return new g2(this.c, j);
    }
}
