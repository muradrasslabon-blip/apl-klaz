package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class j2 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[c1.values().length];
        c = iArr;
        try {
            iArr[c1.Miter.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            c[c1.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            c[c1.Bevel.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[b1.values().length];
        b = iArr2;
        try {
            iArr2[b1.Butt.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[b1.Round.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            b[b1.Square.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[u.values().length];
        a = iArr3;
        try {
            iArr3[u.xMidYMin.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[u.xMidYMid.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[u.xMidYMax.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[u.xMaxYMin.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[u.xMaxYMid.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            a[u.xMaxYMax.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            a[u.xMinYMid.ordinal()] = 7;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            a[u.xMinYMax.ordinal()] = 8;
        } catch (NoSuchFieldError unused14) {
        }
    }
}
