package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.a1;
import kotlinx.coroutines.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends a1 {
    public static final f c;
    public d b;

    static {
        int i = k.c;
        int i2 = k.d;
        long j = k.e;
        String str = k.a;
        f fVar = new f();
        fVar.b = new d(i, i2, str, j);
        c = fVar;
    }

    @Override // kotlinx.coroutines.w
    public final void S(kotlin.coroutines.f fVar, Runnable runnable) {
        d.g(this.b, runnable, 6);
    }

    @Override // kotlinx.coroutines.w
    public final void U(kotlin.coroutines.f fVar, Runnable runnable) {
        d.g(this.b, runnable, 2);
    }

    @Override // kotlinx.coroutines.w
    public final w Y(int i) {
        kotlinx.coroutines.internal.b.c(i);
        return i >= k.c ? this : super.Y(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.w
    public final String toString() {
        return "Dispatchers.Default";
    }
}
