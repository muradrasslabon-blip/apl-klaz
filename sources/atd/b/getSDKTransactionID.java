package atd.b;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.ChallengeResultTimeout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends getSDKAppID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static char[] getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static boolean getSDKReferenceNumber;
    private static boolean getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, int r8) {
        /*
            byte[] r0 = atd.b.getSDKTransactionID.$$a
            int r6 = r6 * 2
            int r6 = r6 + 1
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r8 = r8 + 111
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2a
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.b.getSDKTransactionID.$$c(short, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        ChallengeResultCancelled = 1;
        getDeviceData = 0;
        getMessageVersion = 1;
        getDeviceData();
        View.resolveSize(0, 0);
        getSDKEphemeralPublicKey = (ChallengeResultCancelled + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public getSDKTransactionID() throws Throwable {
        Object[] objArr = new Object[1];
        a(View.MeasureSpec.getSize(0) + 127, null, null, "\u0082\u0081", objArr);
        super(((String) objArr[0]).intern());
    }

    private static void a(int i, String str, int[] iArr, String str2, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        float f;
        long j;
        float f2;
        int length;
        char[] cArr;
        int i4;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        ChallengeResultTimeout challengeResultTimeout = new ChallengeResultTimeout();
        char[] cArr2 = getSDKAppID;
        Class cls = Integer.TYPE;
        int i5 = 2;
        Object obj = null;
        if (cArr2 != null) {
            j = 0;
            int i6 = $11 + 71;
            $10 = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i6 % 2 != 0) {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 1;
                i4 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i4 = 0;
                i3 = 1;
            }
            while (i4 < length) {
                int i7 = $10 + 43;
                int i8 = i5;
                $11 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i7 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                        if (sDKTransactionID == null) {
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2556 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 48597), (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 31, -390605202, false, $$c((short) 0, (short) -1, 0), new Class[]{cls});
                        }
                        cArr[i4] = ((Character) ((Method) sDKTransactionID).invoke(obj, objArr2)).charValue();
                        i5 = i8;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr2[i4])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(View.resolveSize(0, 0) + 2555, (char) (48598 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 30 - TextUtils.lastIndexOf("", '0'), -390605202, false, $$c((short) 0, (short) -1, 0), new Class[]{cls});
                    }
                    cArr[i4] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                    i4++;
                    i5 = i8;
                    obj = null;
                }
            }
            i2 = i5;
            f = BitmapDescriptorFactory.HUE_RED;
            $10 = ($11 + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr2 = cArr;
        } else {
            i2 = 2;
            i3 = 1;
            f = BitmapDescriptorFactory.HUE_RED;
            j = 0;
        }
        Object[] objArr4 = {Integer.valueOf(AuthenticationRequestParameters)};
        Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID3 == null) {
            sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(147 - View.MeasureSpec.getSize(0), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), Color.alpha(0) + 32, 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
        if (getSDKReferenceNumber) {
            int length2 = bArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length2;
            char[] cArr3 = new char[length2];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i9 = challengeResultTimeout.getSDKAppID;
                int i10 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i9 >= i10) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i9] = (char) (cArr2[bArr[(i10 - 1) - i9] + i] - iIntValue);
                Object[] objArr5 = new Object[i2];
                objArr5[i3] = challengeResultTimeout;
                objArr5[0] = challengeResultTimeout;
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID4 == null) {
                    f2 = f;
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1697 - (TypedValue.complexToFraction(0, f2, f2) > f2 ? 1 : (TypedValue.complexToFraction(0, f2, f2) == f2 ? 0 : -1)), (char) View.getDefaultSize(0, 0), 29 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -1620360563, false, $$c((short) 0, (short) -1, i3), new Class[]{Object.class, Object.class});
                } else {
                    f2 = f;
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
                f = f2;
                i3 = 1;
                i2 = 2;
            }
        } else if (getSDKTransactionID) {
            int length3 = charArray.length;
            challengeResultTimeout.AuthenticationRequestParameters = length3;
            char[] cArr4 = new char[length3];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i11 = challengeResultTimeout.getSDKAppID;
                int i12 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i11] = (char) (cArr2[charArray[(i12 - 1) - i11] - i] - iIntValue);
                Object[] objArr6 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID5 == null) {
                    sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(1696 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)) + 28, -1620360563, false, $$c((short) 0, (short) -1, 1), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID5).invoke(null, objArr6);
            }
        } else {
            int length4 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr5 = new char[length4];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i13 = challengeResultTimeout.getSDKAppID;
                int i14 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i13 >= i14) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i13] = (char) (cArr2[iArr[(i14 - 1) - i13] - i] - iIntValue);
                    challengeResultTimeout.getSDKAppID = i13 + 1;
                }
            }
        }
    }

    private static boolean getDeviceData(String str) throws Throwable {
        Object obj;
        int i = getDeviceData + 119;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        long packedPositionForGroup = ExpandableListView.getPackedPositionForGroup(0);
        if (i2 == 0) {
            Object[] objArr = new Object[1];
            a(82 << (packedPositionForGroup > 0L ? 1 : (packedPositionForGroup == 0L ? 0 : -1)), null, null, "\u0082\u0081", objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(127 - (packedPositionForGroup > 0L ? 1 : (packedPositionForGroup == 0L ? 0 : -1)), null, null, "\u0082\u0081", objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern().equals(str);
    }

    public static void init$0() {
        $$a = new byte[]{49, 92, 68, -39};
        $$b = 208;
    }

    @Override // atd.b.getDeviceData
    public final /* synthetic */ boolean getSDKReferenceNumber(String str) throws Throwable {
        int i = getDeviceData + 41;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        String str2 = str;
        if (i % 2 != 0) {
            return getDeviceData(str2);
        }
        boolean deviceData = getDeviceData(str2);
        int i2 = 99 / 0;
        return deviceData;
    }

    public static void getDeviceData() {
        getSDKAppID = new char[]{21854, 21855};
        AuthenticationRequestParameters = 1286296846;
        getSDKTransactionID = true;
        getSDKReferenceNumber = true;
    }
}
