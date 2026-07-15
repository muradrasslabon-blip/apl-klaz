package com.kameleoon.utils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[e.values().length];
        a = iArr;
        try {
            iArr[e.BOOLEAN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[e.STRING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[e.JS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[e.CSS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[e.NUMBER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[e.JSON.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[e.UNKNOWN.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
