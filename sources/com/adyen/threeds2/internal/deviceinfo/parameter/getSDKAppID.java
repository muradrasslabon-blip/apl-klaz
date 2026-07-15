package com.adyen.threeds2.internal.deviceinfo.parameter;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Locale;
import kotlin.text.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static long getSDKReferenceNumber;

    private static String $$c(byte b, int i, short s) {
        byte[] bArr = $$a;
        int i2 = 99 - (s * 2);
        int i3 = b * 2;
        int i4 = 3 - (i * 4);
        byte[] bArr2 = new byte[i3 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 = i4 + i3;
            i4 = i4;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i2;
            if (i5 == i3) {
                return new String(bArr2, 0);
            }
            int i6 = i4 + 1;
            i2 += bArr[i6];
            i4 = i6;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getDeviceData = 0;
        getSDKAppID = 1;
        getSDKReferenceNumber = 6536117052526687148L;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.String r22, int r23, java.lang.Object[] r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKAppID.a(java.lang.String, int, java.lang.Object[]):void");
    }

    public static final Integer getSDKReferenceNumber(String str) {
        str.getClass();
        Integer numJ = v.j(10, str);
        if (numJ == null) {
            getDeviceData = (getSDKAppID + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return null;
        }
        getDeviceData = (getSDKAppID + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
        int iIntValue = numJ.intValue();
        if (iIntValue >= 0) {
            return Integer.valueOf(iIntValue);
        }
        return null;
    }

    public static final Boolean getSDKTransactionID(String str) throws Throwable {
        int i = getSDKAppID + 41;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            str.getClass();
            str.toLowerCase(Locale.ROOT).getClass();
            throw null;
        }
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == 48) {
            Object[] objArr = new Object[1];
            a("\uea74", 60127 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr);
            if (lowerCase.equals(((String) objArr[0]).intern())) {
                return Boolean.FALSE;
            }
        } else if (iHashCode == 49) {
            Object[] objArr2 = new Object[1];
            a("\uea75", Drawable.resolveOpacity(0, 0) + 32621, objArr2);
            if (lowerCase.equals(((String) objArr2[0]).intern())) {
                return Boolean.TRUE;
            }
        } else if (iHashCode == 3569038) {
            Object[] objArr3 = new Object[1];
            a("\uea30\uf7f3톻덮", 7621 - (ViewConfiguration.getEdgeSlop() >> 16), objArr3);
            if (lowerCase.equals(((String) objArr3[0]).intern())) {
                return Boolean.TRUE;
            }
            getDeviceData = (getSDKAppID + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
        } else if (iHashCode == 97196323) {
            Object[] objArr4 = new Object[1];
            a("\uea22㩮䪾髖ꬍ", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 53322, objArr4);
            if (lowerCase.equals(((String) objArr4[0]).intern())) {
                Boolean bool = Boolean.FALSE;
                int i2 = getDeviceData + 71;
                getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 != 0) {
                    return bool;
                }
                throw null;
            }
        }
        return null;
    }

    public static void init$0() {
        $$a = new byte[]{45, 58, -109, -84};
        $$b = 69;
    }
}
