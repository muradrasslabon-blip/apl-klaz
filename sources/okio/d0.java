package okio;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface d0 extends Closeable, Flushable {
    void C(e eVar, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    h0 f();

    void flush();
}
