package io.ktor.utils.io;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class ClosedByteChannelException extends IOException {
    public ClosedByteChannelException(Throwable th) {
        super(th != null ? th.getMessage() : null, th);
    }
}
