package com.adyen.checkout.components.core.paymentmethod;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class IssuerListPaymentMethod extends PaymentMethodDetails {
    public static final o Companion = new o();
    public static final String ISSUER = "issuer";

    public abstract String getIssuer();

    public abstract void setIssuer(String str);
}
