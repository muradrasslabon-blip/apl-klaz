package com.adyen.checkout.components.core.internal.analytics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.adyen.checkout.components.core.internal.util.b.values().length];
        try {
            iArr[com.adyen.checkout.components.core.internal.util.b.ANDROID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.adyen.checkout.components.core.internal.util.b.FLUTTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[com.adyen.checkout.components.core.internal.util.b.REACT_NATIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
