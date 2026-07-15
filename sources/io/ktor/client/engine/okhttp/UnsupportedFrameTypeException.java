package io.ktor.client.engine.okhttp;

import kotlinx.coroutines.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class UnsupportedFrameTypeException extends IllegalArgumentException implements t {
    @Override // kotlinx.coroutines.t
    public final Throwable a() {
        Object obj = null;
        obj.getClass();
        new UnsupportedFrameTypeException("Unsupported frame type: " + ((Object) null));
        throw null;
    }
}
