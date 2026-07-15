package atd.k;

import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKEphemeralPublicKey extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static char[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(short r6, byte r7, int r8) {
        /*
            int r8 = r8 + 4
            int r6 = r6 * 2
            int r0 = r6 + 1
            int r7 = 110 - r7
            byte[] r1 = atd.k.getSDKEphemeralPublicKey.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getSDKEphemeralPublicKey.$$d(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        getDeviceData = 1;
        getSDKTransactionID = 0;
        AuthenticationRequestParameters = 1;
        AuthenticationRequestParameters();
        new getSDKAppID((byte) 0);
        getDeviceData = (getSDKAppID + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = new char[]{63409, 63475, 63397, 63429, 63438, 63437};
    }

    private static void b(String str, boolean z, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        byte[] bArr;
        char c;
        String str2 = str;
        $11 = ($10 + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        atd.bb.ChallengeResultError challengeResultError = new atd.bb.ChallengeResultError();
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr = getSDKReferenceNumber;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i6])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(754517312);
                    if (sDKTransactionID == null) {
                        bArr = bArr2;
                        c = 3;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(TextUtils.lastIndexOf("", '0') + 2944, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), TextUtils.lastIndexOf("", '0', 0) + 38, -258931888, false, $$d((short) 0, (byte) 3, -1), new Class[]{cls});
                    } else {
                        bArr = bArr2;
                        c = 3;
                    }
                    cArr2[i6] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i6++;
                    bArr2 = bArr;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        byte[] bArr3 = bArr2;
        char[] cArr3 = new char[i3];
        System.arraycopy(cArr, i2, cArr3, 0, i3);
        if (bArr3 != null) {
            char[] cArr4 = new char[i3];
            challengeResultError.AuthenticationRequestParameters = 0;
            char c2 = 0;
            while (true) {
                int i7 = challengeResultError.AuthenticationRequestParameters;
                if (i7 >= i3) {
                    break;
                }
                if (bArr3[i7] == 1) {
                    Object[] objArr3 = {Integer.valueOf(cArr3[i7]), Integer.valueOf(c2)};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(788825057);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3095 - TextUtils.indexOf("", "", 0, 0), (char) (TextUtils.indexOf("", "", 0) + 14367), Process.getGidForName("") + 19, -210991631, false, $$d((short) 0, (byte) 2, -1), new Class[]{cls, cls});
                    }
                    cArr4[i7] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i7]), Integer.valueOf(c2)};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-565071239);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((Process.myPid() >> 22) + 2774, (char) (13060 - (ViewConfiguration.getTapTimeout() >> 16)), TextUtils.getOffsetAfter("", 0) + 25, 37336169, false, $$d((short) 0, (byte) 0, -1), new Class[]{cls, cls});
                    }
                    cArr4[i7] = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[challengeResultError.AuthenticationRequestParameters];
                Object[] objArr5 = {challengeResultError, challengeResultError};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(2107237619);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2278 - Color.argb(0, 0, 0, 0), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 65523), 34 - KeyEvent.normalizeMetaState(0), -1577983261, false, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i5 > 0) {
            int i8 = $10 + 29;
            $11 = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i8 % 2 == 0) {
                char[] cArr5 = new char[i3];
                i = 0;
                System.arraycopy(cArr3, 1, cArr5, 0, i3);
                System.arraycopy(cArr5, 0, cArr3, i3 << i5, i5);
                System.arraycopy(cArr5, i5, cArr3, 1, i3 + i5);
            } else {
                i = 0;
                char[] cArr6 = new char[i3];
                System.arraycopy(cArr3, 0, cArr6, 0, i3);
                int i9 = i3 - i5;
                System.arraycopy(cArr6, 0, cArr3, i9, i5);
                System.arraycopy(cArr6, i5, cArr3, 0, i9);
            }
        } else {
            i = 0;
        }
        if (z) {
            $10 = ($11 + 89) % UserVerificationMethods.USER_VERIFY_PATTERN;
            char[] cArr7 = new char[i3];
            challengeResultError.AuthenticationRequestParameters = i;
            while (true) {
                int i10 = challengeResultError.AuthenticationRequestParameters;
                if (i10 >= i3) {
                    break;
                }
                cArr7[i10] = cArr3[(i3 - i10) - 1];
                challengeResultError.AuthenticationRequestParameters = i10 + 1;
            }
            cArr3 = cArr7;
        }
        if (i4 > 0) {
            $11 = ($10 + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
            challengeResultError.AuthenticationRequestParameters = 0;
            while (true) {
                int i11 = challengeResultError.AuthenticationRequestParameters;
                if (i11 >= i3) {
                    break;
                }
                $11 = ($10 + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
                cArr3[i11] = (char) (cArr3[i11] - iArr[2]);
                challengeResultError.AuthenticationRequestParameters = i11 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private static String getSDKAppID() throws Throwable {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.MANUFACTURER);
        Object[] objArr = new Object[1];
        b("\u0000\u0000", false, new int[]{0, 2, 0, 1}, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(Build.MODEL);
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(sb.toString());
        getSDKTransactionID = (AuthenticationRequestParameters + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strM51constructorimpl;
    }

    public static void init$0() {
        $$a = new byte[]{126, -64, 93, -48};
        $$b = 120;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = AuthenticationRequestParameters + 75;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
        }
        int i2 = 37 / 0;
        return DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }
}
