package atd.k;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultError extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static boolean getDeviceData;
    private static int getMessageVersion;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(int r6, short r7, short r8) {
        /*
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r6 = r6 + 4
            int r8 = r8 * 4
            int r8 = r8 + 111
            byte[] r0 = atd.k.ChallengeResultError.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r8 = r6
            r3 = r0
            r4 = r2
            r0 = r7
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            int r6 = r6 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r0
            r0 = r8
            r8 = r6
            r6 = r0
            r0 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeResultError.$$d(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        getMessageVersion = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        AuthenticationRequestParameters();
        View.MeasureSpec.makeMeasureSpec(0, 0);
        new getDeviceData((byte) 0);
        getMessageVersion = (getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = new char[]{21679, 21752, 21746, 21756, 21753, 21751, 21646, 21683, 21757, 21726, 21719, 21677, 21694, 21693};
        getSDKTransactionID = 1286296686;
        getDeviceData = true;
        getSDKAppID = true;
    }

    private static void b(String str, int[] iArr, int i, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] cArr;
        int i2;
        int i3;
        int i4;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $10 = ($11 + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr2 = charArray;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr3 = getSDKReferenceNumber;
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            $11 = ($10 + 91) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i6])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        int doubleTapTimeout = 2555 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        char packedPositionChild = (char) (48597 - ExpandableListView.getPackedPositionChild(0L));
                        int absoluteGravity = 31 - Gravity.getAbsoluteGravity(i5, i5);
                        i4 = i5;
                        byte b = (byte) ($$a[3] + 1);
                        byte b2 = (byte) (b + 1);
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(doubleTapTimeout, packedPositionChild, absoluteGravity, -390605202, false, $$d(b, b2, b2), new Class[]{cls});
                    } else {
                        i4 = i5;
                    }
                    cArr4[i6] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i6++;
                    i5 = i4;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        }
        int i7 = i5;
        Object[] objArr3 = {Integer.valueOf(getSDKTransactionID)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(147 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i7) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i7) == 0.0d ? 0 : -1)), 32 - ((Process.getThreadPriority(i7) + 20) >> 6), 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        int i8 = 1124287645;
        if (getSDKAppID) {
            int i9 = $11 + 49;
            $10 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i9 % 2 != 0) {
                int length2 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length2;
                cArr = new char[length2];
                i2 = 1;
            } else {
                int length3 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                cArr = new char[length3];
                i2 = i7;
            }
            challengeResultTimeout.getSDKAppID = i2;
            while (true) {
                int i10 = challengeResultTimeout.getSDKAppID;
                int i11 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i10] = (char) (cArr3[bArr[(i11 - 1) - i10] + i] - iIntValue);
                Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(i8);
                if (sDKTransactionID3 == null) {
                    int iCombineMeasuredStates = 1697 - View.combineMeasuredStates(0, 0);
                    char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    int iResolveOpacity = 29 - Drawable.resolveOpacity(0, 0);
                    byte b3 = (byte) ($$a[3] + 1);
                    byte b4 = (byte) (b3 + 1);
                    i3 = i8;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iCombineMeasuredStates, c, iResolveOpacity, -1620360563, false, $$d(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                } else {
                    i3 = i8;
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                $11 = ($10 + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
                i8 = i3;
            }
        } else if (getDeviceData) {
            $11 = ($10 + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length4 = cArr2.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr5 = new char[length4];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i12 = challengeResultTimeout.getSDKAppID;
                int i13 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                cArr5[i12] = (char) (cArr3[cArr2[(i13 - 1) - i12] - i] - iIntValue);
                Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID4 == null) {
                    int trimmedLength = TextUtils.getTrimmedLength("") + 29;
                    byte b5 = (byte) ($$a[3] + 1);
                    byte b6 = (byte) (b5 + 1);
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(TextUtils.indexOf("", "", 0) + 1697, (char) (AndroidCharacter.getMirror('0') - '0'), trimmedLength, -1620360563, false, $$d(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
            }
        } else {
            int i14 = 0;
            int length5 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length5;
            char[] cArr6 = new char[length5];
            while (true) {
                challengeResultTimeout.getSDKAppID = i14;
                int i15 = challengeResultTimeout.getSDKAppID;
                int i16 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i15 >= i16) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    $10 = ($11 + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    cArr6[i15] = (char) (cArr3[iArr[(i16 - 1) - i15] - i] - iIntValue);
                    i14 = i15 + 1;
                }
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{5, 67, -107, -2};
        $$b = 153;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[PHI: r6
      0x0032: PHI (r6v6 java.lang.reflect.Field) = (r6v5 java.lang.reflect.Field), (r6v9 java.lang.reflect.Field) binds: [B:11:0x0030, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c A[PHI: r6
      0x003c: PHI (r6v8 java.lang.reflect.Field) = (r6v5 java.lang.reflect.Field), (r6v9 java.lang.reflect.Field) binds: [B:11:0x0030, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r9 = this;
            int r9 = android.os.Build.VERSION.SDK_INT
            java.lang.Class<android.os.Build$VERSION_CODES> r0 = android.os.Build.VERSION_CODES.class
            java.lang.reflect.Field[] r0 = r0.getFields()
            r0.getClass()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Le:
            r4 = 1
            r5 = 0
            if (r3 >= r1) goto L42
            int r6 = atd.k.ChallengeResultError.BuildConfig
            int r6 = r6 + 121
            int r7 = r6 % 128
            atd.k.ChallengeResultError.AuthenticationRequestParameters = r7
            int r6 = r6 % 2
            if (r6 == 0) goto L2a
            r6 = r0[r3]
            int r7 = r6.getInt(r5)
            r8 = 94
            int r8 = r8 / r2
            if (r7 != r9) goto L3c
            goto L32
        L2a:
            r6 = r0[r3]
            int r7 = r6.getInt(r5)
            if (r7 != r9) goto L3c
        L32:
            int r7 = atd.k.ChallengeResultError.AuthenticationRequestParameters
            int r7 = r7 + 33
            int r7 = r7 % 128
            atd.k.ChallengeResultError.BuildConfig = r7
            r7 = r4
            goto L3d
        L3c:
            r7 = r2
        L3d:
            if (r7 != 0) goto L43
            int r3 = r3 + 1
            goto Le
        L42:
            r6 = r5
        L43:
            if (r6 == 0) goto L4a
            java.lang.String r0 = r6.getName()
            goto L4b
        L4a:
            r0 = r5
        L4b:
            if (r0 == 0) goto L8f
            int r1 = r0.length()
            if (r1 != 0) goto L54
            goto L8f
        L54:
            int r1 = atd.k.ChallengeResultError.BuildConfig
            int r1 = r1 + 9
            int r1 = r1 % 128
            atd.k.ChallengeResultError.AuthenticationRequestParameters = r1
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            int r1 = r1 + 127
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r4 = "\u0083\u0088\u0087\u008b\u008a\u0081\u0087\u0089\u0088\u0087\u0089\u0088\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081"
            b(r5, r5, r1, r4, r3)
            r1 = r3[r2]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.String r2 = android.os.Build.VERSION.RELEASE
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r0, r2, r9}
            r0 = 3
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r0)
            java.lang.String r9 = java.lang.String.format(r1, r9)
            java.lang.String r9 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r9)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r9 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r9)
            return r9
        L8f:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r9 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r9.<init>(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeResultError.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int getSDKAppID;
        public static int getSDKReferenceNumber;

        private getDeviceData() {
        }

        public static int getSDKReferenceNumber() {
            int i = getSDKAppID;
            int i2 = i % 6407211;
            getSDKAppID = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int i3 = (int) Runtime.getRuntime().totalMemory();
            getSDKReferenceNumber = i3;
            return i3;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
