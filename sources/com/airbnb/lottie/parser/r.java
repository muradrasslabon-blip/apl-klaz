package com.airbnb.lottie.parser;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.airbnb.lottie.model.layer.g.values().length];
        a = iArr;
        try {
            iArr[com.airbnb.lottie.model.layer.g.LUMA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[com.airbnb.lottie.model.layer.g.LUMA_INVERTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
