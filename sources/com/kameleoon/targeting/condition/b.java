package com.kameleoon.targeting.condition;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[t.values().length];
        a = iArr;
        try {
            iArr[t.CONTAINS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[t.EXACT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[t.REGULAR_EXPRESSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[t.LOWER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[t.EQUAL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[t.GREATER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[t.TRUE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[t.FALSE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[t.AMONG_VALUES.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
