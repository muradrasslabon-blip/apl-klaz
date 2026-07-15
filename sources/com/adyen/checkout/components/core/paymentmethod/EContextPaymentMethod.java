package com.adyen.checkout.components.core.paymentmethod;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EContextPaymentMethod extends PaymentMethodDetails {
    public static final h Companion = new h();
    public static final String FIRST_NAME = "firstName";
    public static final String LAST_NAME = "lastName";
    public static final String SHOPPER_EMAIL = "shopperEmail";
    public static final String TELEPHONE_NUMBER = "telephoneNumber";

    public abstract String getFirstName();

    public abstract String getLastName();

    public abstract String getShopperEmail();

    public abstract String getTelephoneNumber();

    public abstract void setFirstName(String str);

    public abstract void setLastName(String str);

    public abstract void setShopperEmail(String str);

    public abstract void setTelephoneNumber(String str);
}
