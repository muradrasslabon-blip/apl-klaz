package okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class StreamResetException extends IOException {
    public final b a;

    public StreamResetException(b bVar) {
        super("stream was reset: " + bVar);
        this.a = bVar;
    }
}
