package io.ktor.client.network.sockets;

import java.io.IOException;
import java.net.ConnectException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ConnectTimeoutException extends ConnectException {
    public final IOException a;

    public ConnectTimeoutException(String str, IOException iOException) {
        super(str);
        this.a = iOException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
