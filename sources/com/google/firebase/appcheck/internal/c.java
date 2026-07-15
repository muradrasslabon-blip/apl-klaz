package com.google.firebase.appcheck.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[d.values().length];
        a = iArr;
        try {
            iArr[d.DEFAULT_APP_CHECK_TOKEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[d.UNKNOWN_APP_CHECK_TOKEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
