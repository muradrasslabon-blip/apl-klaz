package com.adyen.checkout.card.internal.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[com.adyen.checkout.card.internal.data.model.i.values().length];
        try {
            iArr[com.adyen.checkout.card.internal.data.model.i.OPTIONAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.data.model.i.HIDDEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.data.model.i.REQUIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[com.adyen.checkout.card.internal.ui.model.d.values().length];
        try {
            iArr2[com.adyen.checkout.card.internal.ui.model.d.ALWAYS_SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.ui.model.d.HIDE_FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.ui.model.d.ALWAYS_HIDE.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
