package androidx.compose.runtime.snapshots;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 implements a0 {
    public final androidx.compose.runtime.internal.a a = new androidx.compose.runtime.internal.a(0);

    public final boolean f(int i) {
        return (this.a.get() & i) != 0;
    }

    public final void i(int i) {
        androidx.compose.runtime.internal.a aVar;
        int i2;
        do {
            aVar = this.a;
            i2 = aVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!aVar.compareAndSet(i2, i2 | i));
    }
}
