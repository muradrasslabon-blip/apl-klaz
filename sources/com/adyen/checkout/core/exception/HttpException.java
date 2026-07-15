package com.adyen.checkout.core.exception;

import com.adyen.checkout.core.internal.data.model.ErrorResponseBody;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class HttpException extends CheckoutException {
    public final int a;
    public final ErrorResponseBody b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpException(int i, String str, ErrorResponseBody errorResponseBody) {
        super(str, null);
        str.getClass();
        this.a = i;
        this.b = errorResponseBody;
    }
}
