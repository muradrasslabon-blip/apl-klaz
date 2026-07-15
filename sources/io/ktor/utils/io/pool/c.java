package io.ktor.utils.io.pool;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface c extends AutoCloseable {
    void K0(Object obj);

    void b();

    Object c0();

    @Override // java.lang.AutoCloseable
    default void close() {
        b();
    }
}
