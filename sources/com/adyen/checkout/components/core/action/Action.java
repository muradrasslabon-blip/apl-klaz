package com.adyen.checkout.components.core.action;

import com.adyen.checkout.core.internal.data.model.ModelObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Action extends ModelObject {
    public static final String PAYMENT_DATA = "paymentData";
    public static final String PAYMENT_METHOD_TYPE = "paymentMethodType";
    public static final String TYPE = "type";
    public static final a Companion = new a();
    public static final com.adyen.checkout.core.internal.data.model.c SERIALIZER = new com.google.firebase.perf.logging.b(17);

    public abstract String getPaymentData();

    public abstract String getPaymentMethodType();

    public abstract String getType();

    public abstract void setPaymentData(String str);

    public abstract void setPaymentMethodType(String str);

    public abstract void setType(String str);
}
