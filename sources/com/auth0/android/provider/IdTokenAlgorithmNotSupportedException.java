package com.auth0.android.provider;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class IdTokenAlgorithmNotSupportedException extends TokenValidationException {
    @Override // java.lang.Throwable
    public final String toString() {
        return g1.q(IdTokenAlgorithmNotSupportedException.class.getSuperclass().getName(), ": ", getMessage());
    }
}
