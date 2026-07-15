package com.cyberfend.cyfsecurity;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class s {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        tSRLqt.s.EIa = 8151;
        tSRLqt.r.ILN = 3984;
        tSRLqt.r.tBn = 3574;
        int[] iArr = new int[tSRLqt.r.values().length];
        b = iArr;
        try {
            iArr[tSRLqt.r.COMPLETE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[tSRLqt.r.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[tSRLqt.r.TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[tSRLqt.s.values().length];
        a = iArr2;
        try {
            iArr2[tSRLqt.s.BMP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[tSRLqt.s.CPR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
