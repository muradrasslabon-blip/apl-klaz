package com.lexisnexisrisk.threatmetrix.tmxprofilingconnections;

/* JADX INFO: loaded from: classes5.dex */
public final class BuildConfig {
    public static final int BUILD_ID = 99;
    public static String BUILD_TYPE = null;
    public static final boolean DEBUG = false;
    static String DuiAEZ = null;
    public static String FULL_VERSION_NAME = null;
    public static int Hup = 5420;
    public static int KdH = 2384;
    public static String LIBRARY_PACKAGE_NAME;
    public static String THIRDPARTY_CUSTOMER;
    static String kKKMDq;
    static String ktFVG;

    static {
        TNZ(false);
        LIBRARY_PACKAGE_NAME = ktFVG;
        String str = kKKMDq;
        if ((KdH ^ 2384) == 0) {
            FULL_VERSION_NAME = str;
            BUILD_TYPE = DuiAEZ;
            THIRDPARTY_CUSTOMER = "";
            return;
        }
        while (true) {
            int i = KdH;
            int i2 = i + 13;
            if (i2 == 70) {
                KdH = ((i + i) >> 89) + i;
            } else if (i2 != 123) {
                if (i2 != 319) {
                    if (i2 == 337) {
                        KdH = (i ^ 2628) + i;
                    }
                }
                KdH = (KdH % 86) * 59;
            }
            KdH = ((KdH % 66) >> 125) >> 18;
        }
    }

    public static void TNZ(boolean z) {
        int i;
        kKKMDq = SOhtar.QIcdkv("WÊ¼î:m", 0);
        if ((KdH ^ 2384) != 0) {
            do {
                int i2 = KdH;
                i = i2 + 13;
                if (i == 33) {
                    KdH = (i2 + i2) * 4845;
                }
            } while (i != 142);
            while (true) {
                KdH = (KdH ^ 2709) % 70;
            }
        }
        ktFVG = SOhtar.QIcdkv("Ø\u001bÙ5Çù\u008a¬pr\u0089ëú\u0017è\u00948Ï\n\u007fó\u001eÇTÇ!\u0019÷Ñ\u001dò#ï9ì\u008b9\u0093ôLÏUb\u0094Pë\u0094óÎ'ð\u0082Tâq", 8);
        DuiAEZ = SOhtar.QIcdkv("g¶\u00009Bpñ", 63);
    }
}
