package com.kameleoon.targeting.condition;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class m {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[t.values().length];
        a = iArr;
        try {
            iArr[t.EXACT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[t.CONTAINS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[t.REGULAR_EXPRESSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
