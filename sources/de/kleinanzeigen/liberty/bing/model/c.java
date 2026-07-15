package de.kleinanzeigen.liberty.bing.model;

import de.kleinanzeigen.liberty.bing.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[de.kleinanzeigen.liberty.ads_configuration.c.values().length];
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_VIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_VIP_PREMIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_VIP_PRO.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_SRP_S.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_SRP_B.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_SRP_B_LIST.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_SRP_B_GRID.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_SRP_B_WIDE.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_ZSRP_B.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_ZSRP_B_LIST.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_ZSRP_B_WIDE.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_ZSRP_B_GRID.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LSRP_B.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LSRP_B_LIST.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LSRP_B_GRID.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LSRP_B_WIDE.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LTP_B.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LTP_B_LIST.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LTP_B_WIDE.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.ads_configuration.c.PAGE_ATTR_LTP_B_GRID.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        a = iArr;
        int[] iArr2 = new int[s.values().length];
        try {
            iArr2[s.LSK.ordinal()] = 1;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr2[s.KEYWORD.ordinal()] = 2;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr2[s.CATEGORY_NAME.ordinal()] = 3;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr2[s.CQT.ordinal()] = 4;
        } catch (NoSuchFieldError unused24) {
        }
        b = iArr2;
    }
}
