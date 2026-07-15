package atd.w;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultCompleted extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private static int[] getSDKAppID = null;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        getSDKAppID();
        Process.getThreadPriority(0);
        new getSDKTransactionID((byte) 0);
        int i = getDeviceData + 51;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeResultCompleted(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKAppID() {
        getSDKAppID = new int[]{1479457276, -722819798, 143027132, -462482252, 1849347960, -1059047907, -1331113854, -216145127, -637273042, -501000122, -317255562, 637500112, -830222546, -287840777, 1168437598, 1793290977, 414975488, -1318310773};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        AuthenticationRequestParameters = (getSDKTransactionID + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (Build.VERSION.SDK_INT < 29) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult != null) {
            getSDKTransactionID = (AuthenticationRequestParameters + 35) % UserVerificationMethods.USER_VERIFY_PATTERN;
            String manufacturerCode = telephonyManagerChallengeResult.getManufacturerCode();
            if (manufacturerCode != null) {
                DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(manufacturerCode));
                getSDKTransactionID = (AuthenticationRequestParameters + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return stringValueM50boximpl;
            }
        }
        return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char AuthenticationRequestParameters;
        private static char getDeviceData;
        private static int getMessageVersion;
        private static char getSDKAppID;
        private static int getSDKReferenceNumber;
        private static char getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r6, byte r7, int r8) {
            /*
                int r8 = r8 * 3
                int r8 = 69 - r8
                int r6 = r6 * 2
                int r0 = r6 + 1
                int r7 = r7 + 4
                byte[] r1 = atd.w.ChallengeResultCompleted.getSDKTransactionID.$$c
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L16
                r3 = r1
                r4 = r2
                r1 = r8
                r8 = r7
                goto L2e
            L16:
                r3 = r2
            L17:
                int r7 = r7 + 1
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r6) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L24:
                r4 = r1[r7]
                int r3 = r3 + 1
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L2e:
                int r7 = -r7
                int r7 = r7 + r1
                r1 = r8
                r8 = r7
                r7 = r1
                r1 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.w.ChallengeResultCompleted.getSDKTransactionID.$$e(byte, byte, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            getSDKReferenceNumber = 0;
            getMessageVersion = 1;
            getSDKAppID = (char) 55623;
            getDeviceData = (char) 20509;
            AuthenticationRequestParameters = (char) 55276;
            getSDKTransactionID = (char) 5805;
        }

        private getSDKTransactionID() {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x009c A[PHI: r1 r8 r14 r19 r27
          0x009c: PHI (r1v8 java.lang.reflect.Constructor[]) = (r1v3 java.lang.reflect.Constructor[]), (r1v4 java.lang.reflect.Constructor[]), (r1v9 java.lang.reflect.Constructor[]) binds: [B:16:0x0115, B:91:0x009c, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]
          0x009c: PHI (r8v32 int) = (r8v0 int), (r8v1 int), (r8v0 int) binds: [B:16:0x0115, B:91:0x009c, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]
          0x009c: PHI (r14v12 char) = (r14v0 char), (r14v1 char), (r14v0 char) binds: [B:16:0x0115, B:91:0x009c, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]
          0x009c: PHI (r19v3 int) = (r19v0 int), (r19v1 int), (r19v4 int) binds: [B:16:0x0115, B:91:0x009c, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]
          0x009c: PHI (r27v3 char) = (r27v0 char), (r27v1 char), (r27v5 char) binds: [B:16:0x0115, B:91:0x009c, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0117 A[PHI: r1 r19 r27
          0x0117: PHI (r1v4 java.lang.reflect.Constructor[]) = (r1v3 java.lang.reflect.Constructor[]), (r1v9 java.lang.reflect.Constructor[]) binds: [B:16:0x0115, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]
          0x0117: PHI (r19v1 int) = (r19v0 int), (r19v4 int) binds: [B:16:0x0115, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]
          0x0117: PHI (r27v1 char) = (r27v0 char), (r27v5 char) binds: [B:16:0x0115, B:9:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x026f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int AuthenticationRequestParameters(java.util.List r36) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1406
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.w.ChallengeResultCompleted.getSDKTransactionID.AuthenticationRequestParameters(java.util.List):int");
        }

        private static void a(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            $10 = ($11 + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (str != null) {
                charArray = str.toCharArray();
                $10 = ($11 + 113) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            atd.bb.ChallengeResultCompleted challengeResultCompleted = new atd.bb.ChallengeResultCompleted();
            char[] cArr2 = new char[cArr.length];
            challengeResultCompleted.getDeviceData = 0;
            int i2 = 2;
            char[] cArr3 = new char[2];
            while (true) {
                int i3 = challengeResultCompleted.getDeviceData;
                if (i3 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                cArr3[0] = cArr[i3];
                int i4 = 1;
                cArr3[1] = cArr[i3 + 1];
                int i5 = 58224;
                int i6 = 0;
                while (i6 < 16) {
                    $10 = ($11 + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    char c = cArr3[i4];
                    char c2 = cArr3[0];
                    int i7 = i2;
                    char[] cArr4 = cArr3;
                    int i8 = (c2 + i5) ^ ((c2 << 4) + ((char) (((long) AuthenticationRequestParameters) ^ 5320350835299930193L)));
                    int i9 = c2 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(getSDKTransactionID);
                        objArr2[i7] = Integer.valueOf(i9);
                        objArr2[i4] = Integer.valueOf(i8);
                        objArr2[0] = Integer.valueOf(c);
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                        Class cls = Integer.TYPE;
                        if (sDKTransactionID == null) {
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2828 - ExpandableListView.getPackedPositionType(0L), (char) View.getDefaultSize(0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 27, -362226441, false, $$e((byte) 0, (byte) -1, i4), new Class[]{cls, cls, cls, cls});
                        }
                        char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        cArr4[i4] = cCharValue;
                        char c3 = cArr4[0];
                        int i10 = i4;
                        int i11 = i6;
                        int i12 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) getSDKAppID) ^ 5320350835299930193L)));
                        int i13 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(getDeviceData);
                        objArr3[i7] = Integer.valueOf(i13);
                        objArr3[i10] = Integer.valueOf(i12);
                        objArr3[0] = Integer.valueOf(c3);
                        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                        if (sDKTransactionID2 == null) {
                            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(((Process.getThreadPriority(0) + 20) >> 6) + 2828, (char) Drawable.resolveOpacity(0, 0), 27 - View.MeasureSpec.makeMeasureSpec(0, 0), -362226441, false, $$e((byte) 0, (byte) -1, i10), new Class[]{cls, cls, cls, cls});
                        }
                        cArr4[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                        i5 -= 40503;
                        i6 = i11 + 1;
                        $10 = ($11 + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
                        i2 = i7;
                        cArr3 = cArr4;
                        i4 = 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                int i14 = i2;
                char[] cArr5 = cArr3;
                int i15 = challengeResultCompleted.getDeviceData;
                cArr2[i15] = cArr5[0];
                cArr2[i15 + 1] = cArr5[1];
                i2 = i14;
                Object[] objArr4 = new Object[i2];
                objArr4[1] = challengeResultCompleted;
                objArr4[0] = challengeResultCompleted;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1859796622);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getScrollBarSize() >> 8) + 3156, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 25798), 27 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1296942946, false, $$e((byte) 0, (byte) -1, 0), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                cArr3 = cArr5;
            }
        }

        private static void b(int i, int i2, short s, Object[] objArr) {
            byte[] bArr = $$a;
            int i3 = 122 - i2;
            int i4 = 25 - i;
            byte[] bArr2 = new byte[19 - s];
            int i5 = 18 - s;
            int i6 = -1;
            if (bArr == null) {
                i4++;
                i3 = (i3 + (-i4)) - 11;
            }
            while (true) {
                i6++;
                bArr2[i6] = (byte) i3;
                if (i6 == i5) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                } else {
                    byte b = bArr[i4];
                    i4++;
                    i3 = (i3 + (-b)) - 11;
                }
            }
        }

        public static void init$0() {
            $$a = new byte[]{127, 102, 3, -17, -9, -26, 22, 4, -18, -20, -41, 6, -24, -16, 7, -13, -28, 0, -17, -10, 26, -6, 32, -34, 41, -12, -6, -12};
            $$b = 57;
        }

        public static void init$1() {
            $$c = new byte[]{94, 121, 122, 56};
            $$d = 104;
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }
}
