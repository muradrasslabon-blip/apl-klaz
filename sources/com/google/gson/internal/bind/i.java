package com.google.gson.internal.bind;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[com.google.gson.stream.b.values().length];
        a = iArr;
        try {
            iArr[com.google.gson.stream.b.NAME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[com.google.gson.stream.b.END_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[com.google.gson.stream.b.END_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[com.google.gson.stream.b.END_DOCUMENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
