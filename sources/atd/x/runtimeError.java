package atd.x;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class runtimeError extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    private static char getDeviceData;
    private static int getMessageVersion;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getSDKAppID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(byte r6, short r7, byte r8) {
        /*
            byte[] r0 = atd.x.runtimeError.$$a
            int r8 = r8 * 3
            int r8 = 69 - r8
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r6 = r6 + 1
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            int r7 = r7 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2c:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.runtimeError.$$d(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        ChallengeResult = 1;
        ChallengeResultCancelled = 0;
        getMessageVersion = 1;
        getSDKTransactionID();
        TextUtils.lastIndexOf("", '0');
        new getDeviceData((byte) 0);
        int i = getSDKEphemeralPublicKey + 123;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private runtimeError(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getSDKAppID = getsdkreferencenumber;
    }

    private static void b(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultCompleted challengeResultCompleted = new atd.bb.ChallengeResultCompleted();
        char[] cArr2 = new char[cArr.length];
        challengeResultCompleted.getDeviceData = 0;
        int i2 = 2;
        char[] cArr3 = new char[2];
        $11 = ($10 + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
        while (true) {
            int i3 = challengeResultCompleted.getDeviceData;
            if (i3 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $10 = ($11 + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr3[0] = cArr[i3];
            cArr3[1] = cArr[i3 + 1];
            int i4 = 58224;
            int i5 = 0;
            while (i5 < 16) {
                $11 = ($10 + 37) % UserVerificationMethods.USER_VERIFY_PATTERN;
                char c = cArr3[1];
                char c2 = cArr3[0];
                int i6 = i2;
                char[] cArr4 = cArr3;
                int i7 = (c2 + i4) ^ ((c2 << 4) + ((char) (((long) getSDKReferenceNumber) ^ 5320350835299930193L)));
                int i8 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(AuthenticationRequestParameters);
                    objArr2[i6] = Integer.valueOf(i8);
                    objArr2[1] = Integer.valueOf(i7);
                    objArr2[0] = Integer.valueOf(c);
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                    Class cls = Integer.TYPE;
                    if (sDKTransactionID == null) {
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(((byte) KeyEvent.getModifierMetaStateMask()) + 2829, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 27, -362226441, false, $$d((byte) 0, (short) 0, (byte) 1), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    cArr4[1] = cCharValue;
                    char c3 = cArr4[0];
                    int i9 = (cCharValue + i4) ^ ((cCharValue << 4) + ((char) (((long) getSDKTransactionID) ^ 5320350835299930193L)));
                    int i10 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(getDeviceData);
                    objArr3[i6] = Integer.valueOf(i10);
                    objArr3[1] = Integer.valueOf(i9);
                    objArr3[0] = Integer.valueOf(c3);
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getFadingEdgeLength() >> 16) + 2828, (char) Color.argb(0, 0, 0, 0), View.getDefaultSize(0, 0) + 27, -362226441, false, $$d((byte) 0, (short) 0, (byte) 1), new Class[]{cls, cls, cls, cls});
                    }
                    cArr4[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                    i4 -= 40503;
                    i5++;
                    i2 = i6;
                    cArr3 = cArr4;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i11 = i2;
            char[] cArr5 = cArr3;
            int i12 = challengeResultCompleted.getDeviceData;
            cArr2[i12] = cArr5[0];
            cArr2[i12 + 1] = cArr5[1];
            i2 = i11;
            Object[] objArr4 = new Object[i2];
            objArr4[1] = challengeResultCompleted;
            objArr4[0] = challengeResultCompleted;
            Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1859796622);
            if (sDKTransactionID3 == null) {
                sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getPressedStateDuration() >> 16) + 3156, (char) (25798 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getScrollBarSize() >> 8) + 27, 1296942946, false, $$d((byte) 0, (short) 0, (byte) 0), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID3).invoke(null, objArr4);
            cArr3 = cArr5;
        }
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = (char) 18054;
        getDeviceData = (char) 28158;
        getSDKReferenceNumber = (char) 33724;
        AuthenticationRequestParameters = (char) 48127;
    }

    public static void init$0() {
        $$a = new byte[]{77, -47, 38, 84};
        $$b = 153;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005a, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
    
        return new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002c, code lost:
    
        if (r5 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0048, code lost:
    
        if (r5 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004a, code lost:
    
        r5 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r5));
        atd.x.runtimeError.getMessageVersion = (atd.x.runtimeError.ChallengeResultCancelled + 55) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = atd.x.runtimeError.getMessageVersion
            int r0 = r0 + 85
            int r1 = r0 % 128
            atd.x.runtimeError.ChallengeResultCancelled = r1
            int r0 = r0 % 2
            atd.t.getSDKReferenceNumber r5 = r5.getSDKAppID
            r1 = 0
            r2 = 1
            java.lang.String r3 = "殓釩\udf04庫솬슳䈄꺚悛\udc8d\udd27\uf317\udf28攕\ufdd6❖쿾տ൦ꌾ"
            if (r0 == 0) goto L2f
            int r0 = android.view.ViewConfiguration.getEdgeSlop()
            int r0 = r0 >>> 80
            r4 = 78
            int r4 = r4 / r0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            b(r3, r4, r0)
            r0 = r0[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r5 = r5.AuthenticationRequestParameters(r0)
            if (r5 == 0) goto L5b
            goto L4a
        L2f:
            int r0 = android.view.ViewConfiguration.getEdgeSlop()
            int r0 = r0 >> 16
            int r0 = r0 + 19
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r3, r0, r2)
            r0 = r2[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r5 = r5.AuthenticationRequestParameters(r0)
            if (r5 == 0) goto L5b
        L4a:
            java.lang.String r5 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r5)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r5 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r5)
            int r0 = atd.x.runtimeError.ChallengeResultCancelled
            int r0 = r0 + 55
            int r0 = r0 % 128
            atd.x.runtimeError.getMessageVersion = r0
            return r5
        L5b:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r5 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.runtimeError.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }

    public /* synthetic */ runtimeError(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
    }
}
