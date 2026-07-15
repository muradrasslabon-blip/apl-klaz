package com.adyen.checkout.adyen3ds2.internal.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.adyen.checkout.components.core.action.h.values().length];
        try {
            iArr[com.adyen.checkout.components.core.action.h.FINGERPRINT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.adyen.checkout.components.core.action.h.CHALLENGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
