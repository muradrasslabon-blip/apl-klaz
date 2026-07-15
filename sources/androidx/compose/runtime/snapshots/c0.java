package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public long a;
    public c0 b;

    public c0(long j) {
        this.a = j;
    }

    public abstract void a(c0 c0Var);

    public abstract c0 b();

    public c0 c(long j) {
        c0 c0VarB = b();
        c0VarB.a = j;
        return c0VarB;
    }
}
