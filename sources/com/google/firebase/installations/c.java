package com.google.firebase.installations;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[com.google.firebase.installations.remote.e.values().length];
        b = iArr;
        try {
            iArr[com.google.firebase.installations.remote.e.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[com.google.firebase.installations.remote.e.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[com.google.firebase.installations.remote.e.AUTH_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[com.google.firebase.installations.remote.d.values().length];
        a = iArr2;
        try {
            iArr2[com.google.firebase.installations.remote.d.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[com.google.firebase.installations.remote.d.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
