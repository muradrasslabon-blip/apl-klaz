package com.behaviosec.android;

import com.behaviosec.android.BehavioSecCollector;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* JADX INFO: loaded from: classes5.dex */
public final class BuildConfig {
    public static final int BUILD_ID = 99;
    public static String BUILD_TYPE = null;
    public static final boolean BUILT_AS_MODULE = true;
    public static final boolean DEBUG = false;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String EWiBvE = null;
    public static String FULL_VERSION_NAME = null;
    public static int Fcd = 4678;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String GeKqbi = null;
    public static String LIBRARY_PACKAGE_NAME = null;
    public static String THIRDPARTY_CUSTOMER = null;
    public static String VERSION_NAME = null;
    public static int VqG = 7399;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String YvsZAf;

    /* JADX INFO: Incorrect field signature: Lint; */
    static String bKHrga;

    static {
        mUD(false);
        BUILD_TYPE = GeKqbi;
        LIBRARY_PACKAGE_NAME = bKHrga;
        if (Fcd > 4677) {
            FULL_VERSION_NAME = YvsZAf;
            VERSION_NAME = EWiBvE;
            THIRDPARTY_CUSTOMER = "";
            return;
        }
        while (true) {
            int i = Fcd;
            int i2 = i + 13;
            if (i2 == 35) {
                Fcd = ((i + i) % 38) ^ 2891;
            } else if (i2 == 107) {
                while (true) {
                    Fcd = (Fcd + i) * 75;
                }
            } else if (i2 == 240) {
                while (true) {
                    Fcd = (Fcd * 68) >> FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
                }
            }
        }
    }

    public static /* synthetic */ void mUD(boolean z) {
        int i;
        int i2;
        EWiBvE = IiikXx.uwTqVV("C5\u001cÒÖ", 784);
        int i3 = (BehavioSecCollector.AnonymousClass1.rdLhgk >>> 16) & 65535;
        if ((Fcd ^ 4678) != 0) {
            do {
                i = Fcd;
                i2 = i + 13;
                if (i2 != 8) {
                    if (i2 == 44) {
                        while (true) {
                            Fcd = ((Fcd >> 102) * 86) >> FacebookMediationAdapter.ERROR_FAILED_TO_PRESENT_AD;
                        }
                    } else if (i2 == 141) {
                        Fcd = (i % 117) % 49;
                    }
                }
                Fcd = (Fcd >> 123) >> 93;
                break;
            } while (i2 != 180);
            Fcd = ((Fcd + i) * 58) >> 118;
        }
        YvsZAf = IiikXx.xXYjpf("[\u008cÖPR[", i3 ^ 15616);
        bKHrga = IiikXx.TRcVXj("×\u0081ÿ\u001b9TS¥Ú¿\u0005.F*Íýªú\u0010\n\"E", 64);
        GeKqbi = IiikXx.NXZzvb("C41\u008dË\u001b[", 198);
    }
}
