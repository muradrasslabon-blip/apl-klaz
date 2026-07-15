package atd.as;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.adyen.threeds2.Warning;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResult implements Warning {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static int[] getSDKAppID;
    public static final ChallengeResult getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r5, int r6, byte r7) {
        /*
            int r6 = r6 * 2
            int r0 = 1 - r6
            int r7 = r7 + 112
            int r5 = r5 * 3
            int r5 = 3 - r5
            byte[] r1 = atd.as.ChallengeResult.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r5 = r5 + 1
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            r3 = r1[r5]
        L28:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.ChallengeResult.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        getMessageVersion = 1;
        getDeviceData = 0;
        AuthenticationRequestParameters = 1;
        getDeviceData();
        getSDKReferenceNumber = new ChallengeResult();
        getMessageVersion = (getSDKTransactionID + 125) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private ChallengeResult() {
    }

    private static void a(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        char[] cArr;
        int i4;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr2 = new char[4];
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr2 = getSDKAppID;
        int i5 = -1667528016;
        Class cls = Integer.TYPE;
        int i6 = 16;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i7])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i5);
                    if (sDKTransactionID == null) {
                        i4 = i5;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2224 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (53070 - (ViewConfiguration.getPressedStateDuration() >> 16)), (ViewConfiguration.getPressedStateDuration() >> 16) + 21, 1089703072, false, $$c((byte) 0, 0, (byte) 2), new Class[]{cls});
                    } else {
                        i4 = i5;
                    }
                    iArr3[i7] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    i7++;
                    i5 = i4;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            i2 = i5;
            i3 = 53070;
            $11 = ($10 + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
            iArr2 = iArr3;
        } else {
            i2 = -1667528016;
            i3 = 53070;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = getSDKAppID;
        if (iArr5 != null) {
            $10 = ($11 + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i8 = 0;
            while (i8 < length3) {
                int i9 = i6;
                Object[] objArr3 = {Integer.valueOf(iArr5[i8])};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i2);
                if (sDKTransactionID2 == null) {
                    cArr = cArr2;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(Process.getGidForName("") + 2224, (char) (i3 - KeyEvent.getDeadChar(0, 0)), 21 - (Process.myPid() >> 22), 1089703072, false, $$c((byte) 0, 0, (byte) 2), new Class[]{cls});
                } else {
                    cArr = cArr2;
                }
                iArr6[i8] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                i8++;
                i6 = i9;
                cArr2 = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr4 = cArr2;
        int i10 = i6;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i11 = getmessageversion.getSDKAppID;
            if (i11 >= iArr.length) {
                break;
            }
            int i12 = iArr[i11];
            char c = (char) (i12 >> 16);
            cArr4[0] = c;
            char c2 = (char) i12;
            cArr4[1] = c2;
            char c3 = (char) (iArr[i11 + 1] >> 16);
            cArr4[2] = c3;
            char c4 = (char) iArr[i11 + 1];
            cArr4[3] = c4;
            getmessageversion.getDeviceData = (c << 16) + c2;
            getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i13 = 0;
            while (i13 < i10) {
                int i14 = $10 + 31;
                $11 = i14 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i15 = i14 % 2;
                int i16 = getmessageversion.getDeviceData;
                if (i15 == 0) {
                    int i17 = iArr4[i13] ^ i16;
                    getmessageversion.getDeviceData = i17;
                    Object[] objArr4 = {getmessageversion, Integer.valueOf(atd.bb.getMessageVersion.getSDKReferenceNumber(i17)), getmessageversion, getmessageversion};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2385 - TextUtils.indexOf((CharSequence) "", '0'), (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 19 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -2040903174, false, $$c((byte) 0, 0, (byte) 0), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                    getmessageversion.AuthenticationRequestParameters = iIntValue;
                    i13 += 84;
                } else {
                    int i18 = iArr4[i13] ^ i16;
                    getmessageversion.getDeviceData = i18;
                    Object[] objArr5 = {getmessageversion, Integer.valueOf(atd.bb.getMessageVersion.getSDKReferenceNumber(i18)), getmessageversion, getmessageversion};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                    if (sDKTransactionID4 == null) {
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2386 - (ViewConfiguration.getScrollBarSize() >> 8), (char) (Process.myTid() >> 22), (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 18, -2040903174, false, $$c((byte) 0, 0, (byte) 0), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                    getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                    getmessageversion.AuthenticationRequestParameters = iIntValue2;
                    i13++;
                }
                i10 = 16;
            }
            int i19 = getmessageversion.getDeviceData;
            int i20 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i20;
            getmessageversion.AuthenticationRequestParameters = i19;
            i10 = 16;
            int i21 = i19 ^ iArr4[16];
            getmessageversion.AuthenticationRequestParameters = i21;
            int i22 = i20 ^ iArr4[17];
            getmessageversion.getDeviceData = i22;
            cArr4[0] = (char) (i22 >>> 16);
            cArr4[1] = (char) i22;
            cArr4[2] = (char) (i21 >>> 16);
            cArr4[3] = (char) i21;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i23 = getmessageversion.getSDKAppID;
            cArr3[i23 * 2] = cArr4[0];
            cArr3[(i23 * 2) + 1] = cArr4[1];
            cArr3[(i23 * 2) + 2] = cArr4[2];
            cArr3[(i23 * 2) + 3] = cArr4[3];
            Object[] objArr6 = {getmessageversion, getmessageversion};
            Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID5 == null) {
                sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(1861 - KeyEvent.normalizeMetaState(0), (char) TextUtils.getOffsetBefore("", 0), KeyEvent.getDeadChar(0, 0) + 40, -562771681, false, $$c((byte) 0, 0, (byte) 1), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID5).invoke(null, objArr6);
        }
        String str = new String(cArr3, 0, i);
        int i24 = $11 + 37;
        $10 = i24 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i24 % 2 == 0) {
            objArr[0] = str;
        } else {
            int i25 = 93 / 0;
            objArr[0] = str;
        }
    }

    public static void getDeviceData() {
        getSDKAppID = new int[]{1892317393, 1077554419, 1241817792, 950543368, -553002248, 471223058, -460221325, -1496933293, -471892512, 985121944, 1691913931, -345844256, -848996428, 258790549, -818440129, 1883530144, 836031440, -179677911};
    }

    public static void init$0() {
        $$a = new byte[]{89, 27, 126, -16};
        $$b = 48;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        Object obj;
        int i = getDeviceData + 55;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            a(new int[]{1166211332, 317777319}, TextUtils.indexOf("", "") * 5, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(new int[]{1166211332, 317777319}, 4 - TextUtils.indexOf("", ""), objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        int i2 = AuthenticationRequestParameters + 43;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        Object obj;
        int i = AuthenticationRequestParameters + 105;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            a(new int[]{-1091907472, -476016456, 1013106490, -505211855, 1506698053, -566934053, 1550875773, -1437987365, -116692319, -2112488214, -638454732, 1791332046, 1521051031, 1867506020, -234499040, -792353592, 1357158710, -1484904940, 947941043, 952381983, -475258685, -1214459048}, 34 / ((byte) KeyEvent.getModifierMetaStateMask()), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(new int[]{-1091907472, -476016456, 1013106490, -505211855, 1506698053, -566934053, 1550875773, -1437987365, -116692319, -2112488214, -638454732, 1791332046, 1521051031, 1867506020, -234499040, -792353592, 1357158710, -1484904940, 947941043, 952381983, -475258685, -1214459048}, ((byte) KeyEvent.getModifierMetaStateMask()) + 43, objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        int i2 = AuthenticationRequestParameters + 31;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        int i = AuthenticationRequestParameters + 43;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return Warning.Severity.HIGH;
        }
        Warning.Severity severity = Warning.Severity.LOW;
        throw null;
    }
}
