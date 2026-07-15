package com.adyen.checkout.components.core.paymentmethod;

import com.adyen.checkout.core.internal.data.model.ModelObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class PaymentMethodDetails extends ModelObject {
    public static final String CHECKOUT_ATTEMPT_ID = "checkoutAttemptId";
    public static final String SDK_DATA = "sdkData";
    public static final String TYPE = "type";
    public static final a0 Companion = new a0();
    public static final com.adyen.checkout.core.internal.data.model.c SERIALIZER = new com.google.firebase.perf.logging.b(25);

    public abstract String getCheckoutAttemptId();

    public abstract String getSdkData();

    public abstract String getType();

    public abstract void setCheckoutAttemptId(String str);

    public abstract void setSdkData(String str);

    public abstract void setType(String str);

    @kotlin.c
    public static /* synthetic */ void getCheckoutAttemptId$annotations() {
    }
}
