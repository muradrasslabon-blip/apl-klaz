package io.ktor.websocket;

import kotlinx.coroutines.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class FrameTooBigException extends Exception implements t {
    @Override // kotlinx.coroutines.t
    public final Throwable a() {
        FrameTooBigException frameTooBigException = new FrameTooBigException();
        frameTooBigException.initCause(this);
        return frameTooBigException;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Frame is too big: 0";
    }
}
