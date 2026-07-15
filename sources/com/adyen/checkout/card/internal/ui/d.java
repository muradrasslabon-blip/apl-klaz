package com.adyen.checkout.card.internal.ui;

import com.adyen.checkout.card.internal.ui.model.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[t.values().length];
        try {
            iArr[t.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[t.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[com.adyen.checkout.card.internal.ui.model.d.values().length];
        try {
            iArr2[com.adyen.checkout.card.internal.ui.model.d.ALWAYS_SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.ui.model.d.ALWAYS_HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[com.adyen.checkout.card.internal.ui.model.d.HIDE_FIRST.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr2;
        int[] iArr3 = new int[com.adyen.checkout.card.n.values().length];
        try {
            iArr3[com.adyen.checkout.card.n.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[com.adyen.checkout.card.n.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr3;
        int[] iArr4 = new int[com.adyen.checkout.card.o.values().length];
        try {
            iArr4[com.adyen.checkout.card.o.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr4[com.adyen.checkout.card.o.HIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        c = iArr4;
    }
}
