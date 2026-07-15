package com.adyen.threeds2.exception;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class SDKRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 3282225212522028461L;
    private final String mErrorCode;

    public SDKRuntimeException(String str, String str2, Throwable th) {
        super(str, th);
        this.mErrorCode = str2;
    }

    public final String getErrorCode() {
        return this.mErrorCode;
    }
}
