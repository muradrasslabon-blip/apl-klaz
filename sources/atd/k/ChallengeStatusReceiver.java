package atd.k;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeStatusReceiver extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    private static char[] getDeviceData;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static boolean getSDKTransactionID;
    private final Application AuthenticationRequestParameters;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(short r5, short r6, short r7) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r0 = atd.k.ChallengeStatusReceiver.$$a
            int r7 = r7 * 4
            int r7 = r7 + 111
            int r5 = r5 * 3
            int r5 = 1 - r5
            byte[] r1 = new byte[r5]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r7
            r3 = r2
            r7 = r5
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r4 = r0[r6]
        L27:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeStatusReceiver.$$d(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResult = 0;
        ChallengeResultCancelled = 1;
        getSDKEphemeralPublicKey = 0;
        BuildConfig = 1;
        AuthenticationRequestParameters();
        TextUtils.getCapsMode("", 0, 0);
        new getDeviceData((byte) 0);
        int i = ChallengeResult + 11;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ChallengeStatusReceiver(Application application) {
        application.getClass();
        this.AuthenticationRequestParameters = application;
    }

    public static void AuthenticationRequestParameters() {
        getDeviceData = new char[]{21688, 21755, 21743, 21722, 21671, 21679};
        getSDKReferenceNumber = 1286296727;
        getSDKAppID = true;
        getSDKTransactionID = true;
    }

    private static void b(String str, int[] iArr, int i, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            $11 = ($10 + 97) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr2 = getDeviceData;
        Class cls = Integer.TYPE;
        int i2 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i3 = 0;
            while (i3 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        int iResolveSize = View.resolveSize(i2, i2) + 2555;
                        char cIndexOf = (char) (TextUtils.indexOf("", "", i2) + 48598);
                        int iIndexOf = TextUtils.indexOf("", "", i2) + 31;
                        byte b = (byte) ($$a[3] - 1);
                        byte b2 = b;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(iResolveSize, cIndexOf, iIndexOf, -390605202, false, $$d(b, b2, b2), new Class[]{cls});
                    }
                    cArr3[i3] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i3++;
                    i2 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(getSDKReferenceNumber)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(147 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 32 - TextUtils.indexOf("", "", 0), 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        if (getSDKTransactionID) {
            $11 = ($10 + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length2 = bArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length2;
            char[] cArr4 = new char[length2];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i4 = challengeResultTimeout.getSDKAppID;
                int i5 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i4] = (char) (cArr2[bArr[(i5 - 1) - i4] + i] - iIntValue);
                Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID3 == null) {
                    int iRgb = Color.rgb(0, 0, 0) + 16778913;
                    char cGreen = (char) Color.green(0);
                    int defaultSize = View.getDefaultSize(0, 0) + 29;
                    byte b3 = $$a[3];
                    byte b4 = (byte) (b3 - 1);
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iRgb, cGreen, defaultSize, -1620360563, false, $$d(b4, b4, b3), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                $11 = ($10 + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }
        } else if (getSDKAppID) {
            int length3 = cArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length3;
            char[] cArr5 = new char[length3];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i6 = challengeResultTimeout.getSDKAppID;
                int i7 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i6 >= i7) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i8 = $10 + 43;
                $11 = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i8 % 2 == 0) {
                    cArr5[i6] = (char) (cArr2[cArr[(i7 + 1) - i6] * i] + iIntValue);
                    Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID4 == null) {
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1697;
                        char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 29;
                        byte b5 = $$a[3];
                        byte b6 = (byte) (b5 - 1);
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(doubleTapTimeout, cIndexOf2, iMakeMeasureSpec, -1620360563, false, $$d(b6, b6, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID4).invoke(null, objArr5);
                } else {
                    cArr5[i6] = (char) (cArr2[cArr[(i7 - 1) - i6] - i] - iIntValue);
                    Object[] objArr6 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID5 == null) {
                        int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1697;
                        char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                        int i9 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 28;
                        byte b7 = $$a[3];
                        byte b8 = (byte) (b7 - 1);
                        sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(doubleTapTimeout2, offsetAfter, i9, -1620360563, false, $$d(b8, b8, b7), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID5).invoke(null, objArr6);
                }
                $11 = ($10 + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }
        } else {
            int length4 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr6 = new char[length4];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i10 = challengeResultTimeout.getSDKAppID;
                int i11 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i10 >= i11) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i10] = (char) (cArr2[iArr[(i11 - 1) - i10] - i] - iIntValue);
                    challengeResultTimeout.getSDKAppID = i10 + 1;
                }
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{55, 68, 17, 1};
        $$b = 143;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = atd.k.ChallengeStatusReceiver.getSDKEphemeralPublicKey
            int r0 = r0 + 21
            int r1 = r0 % 128
            atd.k.ChallengeStatusReceiver.BuildConfig = r1
            r1 = 2
            int r0 = r0 % r1
            android.app.Application r6 = r6.AuthenticationRequestParameters
            r2 = 0
            if (r0 == 0) goto L83
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r0 = r6.heightPixels
            if (r0 < 0) goto L7b
            r3 = 1000000(0xf4240, float:1.401298E-39)
            if (r0 >= r3) goto L7b
            int r0 = atd.k.ChallengeStatusReceiver.getSDKEphemeralPublicKey
            int r4 = r0 + 51
            int r5 = r4 % 128
            atd.k.ChallengeStatusReceiver.BuildConfig = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L2c
            goto L7b
        L2c:
            int r0 = r0 + 13
            int r4 = r0 % 128
            atd.k.ChallengeStatusReceiver.BuildConfig = r4
            int r0 = r0 % r1
            int r4 = r6.widthPixels
            r5 = 0
            if (r0 != 0) goto L3e
            r0 = 77
            int r0 = r0 / r5
            if (r4 < 0) goto L7b
            goto L40
        L3e:
            if (r4 < 0) goto L7b
        L40:
            if (r4 >= r3) goto L7b
            int r0 = android.view.ViewConfiguration.getPressedStateDuration()
            int r0 = r0 >> 16
            int r0 = r0 + 127
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "\u0082\u0081\u0083\u0082\u0081"
            b(r2, r2, r0, r4, r3)
            r0 = r3[r5]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            int r2 = r6.widthPixels
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r6 = r6.heightPixels
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r2, r6}
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r1)
            java.lang.String r6 = java.lang.String.format(r0, r6)
            java.lang.String r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r6)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r6)
            return r6
        L7b:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r6 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r6.<init>(r0)
            return r6
        L83:
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r6 = r6.heightPixels
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.ChallengeStatusReceiver.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int getSDKAppID;
        public static int getSDKTransactionID;

        private getDeviceData() {
        }

        public static int AuthenticationRequestParameters() {
            int i = getSDKTransactionID;
            int i2 = i % 5098597;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return getSDKAppID;
            }
            int iMyPid = Process.myPid();
            getSDKAppID = iMyPid;
            return iMyPid;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
