package atd.x;

import android.app.Application;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static boolean getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    private static String $$d(short s, int i, short s2) {
        int i2 = (i * 4) + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
        int i3 = s * 2;
        int i4 = 3 - (s2 * 3);
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[1 - i3];
        int i5 = 0 - i3;
        int i6 = -1;
        if (bArr == null) {
            i2 += i5;
        }
        while (true) {
            i6++;
            i4++;
            bArr2[i6] = (byte) i2;
            if (i6 == i5) {
                return new String(bArr2, 0);
            }
            i2 += bArr[i4];
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        BuildConfig = 1;
        ChallengeResult = 0;
        ChallengeResultCancelled = 1;
        getSDKTransactionID();
        TextUtils.getOffsetAfter("", 0);
        new AuthenticationRequestParameters((byte) 0);
        getSDKEphemeralPublicKey = (BuildConfig + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getSDKReferenceNumber(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getDeviceData = getsdkreferencenumber;
    }

    private static void b(String str, int[] iArr, int i, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr = AuthenticationRequestParameters;
        Class cls = Integer.TYPE;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i2])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2554 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (48598 - TextUtils.getOffsetAfter("", 0)), 31 - (ViewConfiguration.getLongPressTimeout() >> 16), -390605202, false, $$d((short) 0, 0, (short) 0), new Class[]{cls});
                    }
                    cArr2[i2] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            $11 = ($10 + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr = cArr2;
        }
        Object[] objArr3 = {Integer.valueOf(getSDKReferenceNumber)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        long j = 0;
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(ExpandableListView.getPackedPositionGroup(0L) + 147, (char) View.getDefaultSize(0, 0), View.resolveSize(0, 0) + 32, 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        if (getSDKAppID) {
            int length2 = bArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length2;
            char[] cArr3 = new char[length2];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i3 = challengeResultTimeout.getSDKAppID;
                int i4 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i3 >= i4) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                long j2 = j;
                int i5 = $11 + 45;
                $10 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i5 % 2 != 0) {
                    cArr3[i3] = (char) (cArr[bArr[i4 >>> i3] / i] << iIntValue);
                    Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(TextUtils.indexOf((CharSequence) "", '0', 0) + 1698, (char) Color.blue(0), 30 - (ViewConfiguration.getZoomControlsTimeout() > j2 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j2 ? 0 : -1)), -1620360563, false, $$d((short) 0, 1, (short) 0), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID3).invoke(null, objArr4);
                } else {
                    cArr3[i3] = (char) (cArr[bArr[(i4 - 1) - i3] + i] - iIntValue);
                    Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID4 == null) {
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(Color.rgb(0, 0, 0) + 16778913, (char) Gravity.getAbsoluteGravity(0, 0), (SystemClock.uptimeMillis() > j2 ? 1 : (SystemClock.uptimeMillis() == j2 ? 0 : -1)) + 28, -1620360563, false, $$d((short) 0, 1, (short) 0), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID4).invoke(null, objArr5);
                }
                j = j2;
            }
        } else if (getSDKTransactionID) {
            $10 = ($11 + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length3 = charArray.length;
            challengeResultTimeout.AuthenticationRequestParameters = length3;
            char[] cArr4 = new char[length3];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i6 = challengeResultTimeout.getSDKAppID;
                int i7 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i6 >= i7) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i6] = (char) (cArr[charArray[(i7 - 1) - i6] - i] - iIntValue);
                Object[] objArr6 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID5 == null) {
                    sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(View.MeasureSpec.getMode(0) + 1697, (char) TextUtils.getCapsMode("", 0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 29, -1620360563, false, $$d((short) 0, 1, (short) 0), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID5).invoke(null, objArr6);
            }
        } else {
            int length4 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr5 = new char[length4];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i8 = challengeResultTimeout.getSDKAppID;
                int i9 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i8 >= i9) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i8] = (char) (cArr[iArr[(i9 - 1) - i8] - i] - iIntValue);
                    challengeResultTimeout.getSDKAppID = i8 + 1;
                }
            }
        }
    }

    public static void getSDKTransactionID() {
        AuthenticationRequestParameters = new char[]{21725, 21704, 21711, 21751, 21697, 21696, 21727, 21703, 21699, 21744, 21701, 21710, 21746, 21747, 21693, 21644, 21686, 21684};
        getSDKReferenceNumber = 1286296700;
        getSDKTransactionID = true;
        getSDKAppID = true;
    }

    public static void init$0() {
        $$a = new byte[]{11, -110, -81, 44};
        $$b = 132;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005c, code lost:
    
        return com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
    
        return new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002e, code lost:
    
        if (r6 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        if (r6 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004c, code lost:
    
        atd.x.getSDKReferenceNumber.ChallengeResultCancelled = (atd.x.getSDKReferenceNumber.ChallengeResult + 13) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = atd.x.getSDKReferenceNumber.ChallengeResultCancelled
            int r0 = r0 + 13
            int r1 = r0 % 128
            atd.x.getSDKReferenceNumber.ChallengeResult = r1
            int r0 = r0 % 2
            atd.t.getSDKReferenceNumber r6 = r6.getDeviceData
            r1 = 0
            r2 = 1
            java.lang.String r3 = "\u008e\u008c\u008b\u0088\u008b\u008d\u0083\u0087\u008c\u0083\u008b\u008a\u0081\u0089\u0083\u0082\u0083\u0085\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0082\u0081"
            java.lang.String r4 = ""
            r5 = 0
            if (r0 == 0) goto L31
            r0 = 99
            int r0 = android.text.TextUtils.indexOf(r4, r0)
            int r0 = 4794 - r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r5, r5, r0, r3, r2)
            r0 = r2[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r6 = r6.AuthenticationRequestParameters(r0)
            if (r6 == 0) goto L5d
            goto L4c
        L31:
            r0 = 48
            int r0 = android.text.TextUtils.indexOf(r4, r0)
            int r0 = r0 + 128
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r5, r5, r0, r3, r2)
            r0 = r2[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r6 = r6.AuthenticationRequestParameters(r0)
            if (r6 == 0) goto L5d
        L4c:
            int r0 = atd.x.getSDKReferenceNumber.ChallengeResult
            int r0 = r0 + 13
            int r0 = r0 % 128
            atd.x.getSDKReferenceNumber.ChallengeResultCancelled = r0
            java.lang.String r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r6)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r6)
            return r6
        L5d:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r6 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKReferenceNumber.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKReferenceNumber(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
    }
}
