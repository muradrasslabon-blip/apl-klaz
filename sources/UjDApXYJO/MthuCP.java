package UjDApXYJO;

import androidx.camera.camera2.adapter.b0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class MthuCP {
    public static int MAs = 7530;
    public static int hhd = 4105;

    private MthuCP() {
    }

    public static void GKOAcb(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException unused) {
        }
    }

    public static double RTYVSn(double d, double d2) {
        int i;
        int i2;
        if (!Double.isNaN(d)) {
            boolean zIsInfinite = Double.isInfinite(d);
            int i3 = MAs;
            if (hhd <= 4104) {
                do {
                    int i4 = hhd;
                    i2 = i4 + 78;
                    if (i2 != 99) {
                        if (i2 == 267) {
                            hhd = b0.i(i4, i4, 2, 1);
                        } else if (i2 == 443) {
                            while (true) {
                                hhd = ((hhd + i4) * 43) >> 39;
                            }
                        }
                    }
                    while (true) {
                        hhd *= 975;
                    }
                } while (i2 != 566);
                while (true) {
                    hhd = (hhd % 90) ^ 1612;
                }
            } else {
                if (i3 <= 7529) {
                    while (true) {
                        int i5 = MAs;
                        int i6 = i5 + 26;
                        if (i6 == 29) {
                            break;
                        }
                        if (i6 == 216) {
                            MAs = (i5 >> 10) % 102;
                            if ((hhd ^ 4105) != 0) {
                                while (true) {
                                    i = hhd;
                                    int i7 = i + 52;
                                    if (i7 != 40) {
                                        if (i7 == 126) {
                                            hhd = ((i >> 87) % 30) + i;
                                            break;
                                        }
                                        if (i7 == 303) {
                                            hhd = (hhd ^ 1466) + i;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                while (true) {
                                    hhd = ((hhd >> 93) * 41) + i;
                                    hhd = (hhd ^ 1466) + i;
                                }
                            }
                        }
                    }
                    MAs = (MAs % 78) >> 97;
                    if ((hhd ^ 4105) != 0) {
                        while (true) {
                            int i8 = hhd;
                            if (i8 + 26 == 13) {
                                hhd = (i8 % 113) + i8;
                            }
                        }
                    }
                }
                if (!zIsInfinite) {
                    return YvikvQ(d, 5);
                }
            }
        }
        return YvikvQ(d2, 5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x006a, code lost:
    
        r5 = ((UjDApXYJO.MthuCP.hhd >> com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) + r1) * 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5 A[LOOP:2: B:56:0x00b5->B:104:0x00b5, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double YvikvQ(double r5, int r7) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: UjDApXYJO.MthuCP.YvikvQ(double, int):double");
    }

    public static double RTYVSn(double d) {
        return RTYVSn(d, 0.0d);
    }
}
