package com.lexisnexisrisk.threatmetrix.tmxprofilingmodule;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: loaded from: classes4.dex */
public class eXjWj {
    public static int Dgw = 8254;
    public static int FSD = 8156;
    static char[] IqJvIQ;

    static {
        TxsZVE();
    }

    public static void TxsZVE() {
        int i;
        if (FSD <= 8155) {
            while (true) {
                int i2 = FSD;
                int i3 = i2 + 13;
                if (i3 == 55) {
                    FSD = (i2 >> 61) + i2;
                } else if (i3 == 201) {
                    i = (i2 ^ 3461) % 53;
                    break;
                } else if (i3 == 236) {
                    i = i2 * 871;
                    break;
                } else if (i3 == 360) {
                    while (true) {
                        FSD = (FSD >> 60) + i2;
                    }
                }
            }
            FSD = i;
        }
        char[] cArr = {31099, 27867, 4497, 1991, 20517, 9869, 6685, 20273};
        char[] cArr2 = new char[FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE];
        int i4 = 3;
        for (int i5 = 0; i5 < 106; i5++) {
            i4 = (((i4 + (i4 ^ i5)) + FacebookMediationAdapter.ERROR_NULL_CONTEXT) + cArr[i5 & 7]) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
            cArr2[i5] = (char) i4;
        }
        IqJvIQ = cArr2;
    }

    /* JADX WARN: Path cross not found for [B:113:?, B:105:?], limit reached: 124 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0119  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0127 -> B:71:0x0104). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String XvnKsU(java.lang.String r9, int r10) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lexisnexisrisk.threatmetrix.tmxprofilingmodule.eXjWj.XvnKsU(java.lang.String, int):java.lang.String");
    }
}
