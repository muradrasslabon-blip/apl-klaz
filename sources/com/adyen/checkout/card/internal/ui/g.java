package com.adyen.checkout.card.internal.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class g {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[com.adyen.checkout.card.internal.util.b.values().length];
        try {
            iArr[com.adyen.checkout.card.internal.util.b.INVALID_ILLEGAL_CHARACTERS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.util.b.INVALID_TOO_SHORT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.util.b.INVALID_TOO_LONG.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.util.b.INVALID_UNSUPPORTED_BRAND.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.util.b.INVALID_LUHN_CHECK.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.util.b.INVALID_OTHER_REASON.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[com.adyen.checkout.card.internal.util.b.VALID.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
        int[] iArr2 = new int[com.adyen.checkout.card.internal.util.a.values().length];
        try {
            iArr2[com.adyen.checkout.card.internal.util.a.VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.util.a.VALID_NOT_REQUIRED.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.util.a.INVALID_TOO_FAR_IN_THE_FUTURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.util.a.INVALID_TOO_OLD.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.util.a.INVALID_OTHER_REASON.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
        b = iArr2;
        int[] iArr3 = new int[com.adyen.checkout.card.internal.util.e.values().length];
        try {
            iArr3[com.adyen.checkout.card.internal.util.e.VALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[com.adyen.checkout.card.internal.util.e.VALID_HIDDEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[com.adyen.checkout.card.internal.util.e.VALID_OPTIONAL_EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr3[com.adyen.checkout.card.internal.util.e.INVALID.ordinal()] = 4;
        } catch (NoSuchFieldError unused16) {
        }
        c = iArr3;
    }
}
