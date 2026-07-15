package atd.p;

import android.app.Application;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import atd.bb.onCompletion;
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
    private static int BuildConfig;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    private static long getSDKAppID;
    private static char getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(byte r6, byte r7, short r8) {
        /*
            int r7 = r7 * 4
            int r0 = 1 - r7
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r8 = r8 + 68
            byte[] r1 = atd.p.getSDKEphemeralPublicKey.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2e
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r8 = -r8
            int r8 = r8 + r1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.p.getSDKEphemeralPublicKey.$$d(byte, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResultCancelled = 0;
        ChallengeResult = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        getSDKTransactionID();
        ViewConfiguration.getEdgeSlop();
        View.MeasureSpec.makeMeasureSpec(0, 0);
        new getSDKReferenceNumber((byte) 0);
        ChallengeResult = (ChallengeResultCancelled + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getSDKEphemeralPublicKey(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getDeviceData = getsdkreferencenumber;
    }

    private static void b(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2 = $10;
        int i3 = i2 + 75;
        $11 = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        char c2 = 2;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            $11 = (i2 + 41) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        onCompletion oncompletion = new onCompletion();
        int length = charArray3.length;
        char[] cArr2 = new char[length];
        int length2 = cArr.length;
        char[] cArr3 = new char[length2];
        System.arraycopy(charArray3, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        oncompletion.getDeviceData = 0;
        $10 = ($11 + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
        while (oncompletion.getDeviceData < length3) {
            $10 = ($11 + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2069 - View.MeasureSpec.getSize(0), (char) (44657 - Color.argb(0, 0, 0, 0)), 32 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), -397560981, false, $$d((byte) 0, (byte) 0, (short) 49), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3095 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (14366 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 18 - Color.red(0), -1211924053, false, $$d((byte) 0, (byte) 0, (short) 50), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(obj, objArr3)).intValue();
                int i4 = cArr2[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[c2] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[0] = oncompletion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(1428 - View.combineMeasuredStates(0, 0), (char) View.resolveSizeAndState(0, 0, 0), TextUtils.getOffsetBefore("", 0) + 30, -1183253656, false, $$d((byte) 0, (byte) 0, (short) 51), new Class[]{Object.class, cls, cls});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr2[iIntValue2] * 32718), Integer.valueOf(cArr3[iIntValue])};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(View.MeasureSpec.getSize(0) + 2774, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 13059), 25 - TextUtils.getTrimmedLength(""), -320602145, false, $$d((byte) 0, (byte) 0, (short) 0), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr2[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i5 = oncompletion.getDeviceData;
                cArr4[i5] = (char) (((((long) (r2 ^ charArray2[i5])) ^ (getSDKAppID ^ 1905653906042338631L)) ^ ((long) ((int) (((long) getSDKTransactionID) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getSDKReferenceNumber) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i5 + 1;
                c2 = 2;
                obj = null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr4);
        int i6 = $10 + 13;
        $11 = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i6 % 2 != 0) {
            objArr[0] = str4;
        } else {
            int i7 = 17 / 0;
            objArr[0] = str4;
        }
    }

    public static void getSDKTransactionID() {
        getSDKAppID = 1905653906042338631L;
        getSDKTransactionID = -2038612665;
        getSDKReferenceNumber = (char) 14870;
    }

    public static void init$0() {
        $$a = new byte[]{78, 97, 15, -120};
        $$b = 232;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069 A[PHI: r13
      0x0069: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v7 java.lang.String) binds: [B:8:0x0067, B:5:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r13 = this;
            int r0 = atd.p.getSDKEphemeralPublicKey.BuildConfig
            int r0 = r0 + 7
            int r1 = r0 % 128
            atd.p.getSDKEphemeralPublicKey.AuthenticationRequestParameters = r1
            int r0 = r0 % 2
            atd.t.getSDKReferenceNumber r13 = r13.getDeviceData
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3d
            long r3 = android.os.SystemClock.elapsedRealtimeNanos()
            r5 = 1
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r7 = r0 * (-1)
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r0 = r0 + 27291
            char r10 = (char) r0
            java.lang.Object[] r12 = new java.lang.Object[r2]
            java.lang.String r8 = "艏몆\ueca7㱠"
            java.lang.String r9 = "ꩿਲ਼⦈崉椿휬Ꮽ侂琐ꣁ债쇧ꊘ\ue494"
            java.lang.String r11 = "\u0000\u0000\u0000\u0000"
            b(r7, r8, r9, r10, r11, r12)
            r0 = r12[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r13 = r13.AuthenticationRequestParameters(r0)
            if (r13 == 0) goto L7c
            goto L69
        L3d:
            long r3 = android.os.SystemClock.elapsedRealtimeNanos()
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r7 = r0 + (-1)
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r0 = 24813 - r0
            char r10 = (char) r0
            java.lang.Object[] r12 = new java.lang.Object[r2]
            java.lang.String r8 = "艏몆\ueca7㱠"
            java.lang.String r9 = "ꩿਲ਼⦈崉椿휬Ꮽ侂琐ꣁ债쇧ꊘ\ue494"
            java.lang.String r11 = "\u0000\u0000\u0000\u0000"
            b(r7, r8, r9, r10, r11, r12)
            r0 = r12[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r13 = r13.AuthenticationRequestParameters(r0)
            if (r13 == 0) goto L7c
        L69:
            java.lang.Boolean r13 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKAppID.getSDKTransactionID(r13)
            if (r13 == 0) goto L7c
            int r0 = atd.p.getSDKEphemeralPublicKey.BuildConfig
            int r0 = r0 + 79
            int r0 = r0 % 128
            atd.p.getSDKEphemeralPublicKey.AuthenticationRequestParameters = r0
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$BooleanValue r13 = androidx.room.coroutines.f.i(r13)
            return r13
        L7c:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r13 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r13.<init>(r0)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.p.getSDKEphemeralPublicKey.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        public static int getSDKReferenceNumber;
        public static int getSDKTransactionID;

        private getSDKReferenceNumber() {
        }

        public static int AuthenticationRequestParameters() {
            int i = getSDKReferenceNumber;
            int i2 = i % 5354625;
            getSDKReferenceNumber = i + 1;
            if (i2 != 0) {
                return getSDKTransactionID;
            }
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            getSDKTransactionID = iFreeMemory;
            return iFreeMemory;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKEphemeralPublicKey(Application application) {
        this(application, new atd.t.getSDKAppID(application));
    }
}
