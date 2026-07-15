package atd.x;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
import android.view.View;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResult extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(byte r6, byte r7, int r8) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 98
            byte[] r0 = atd.x.ChallengeResult.$$a
            int r6 = r6 * 4
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2e
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r0
            int r6 = r6 + 1
            r0 = r3
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.ChallengeResult.$$d(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        AuthenticationRequestParameters = 0;
        BuildConfig = 1;
        getSDKTransactionID = 0;
        getSDKReferenceNumber = 1;
        getSDKAppID();
        ViewConfiguration.getScrollDefaultDelay();
        ViewConfiguration.getZoomControlsTimeout();
        ViewConfiguration.getZoomControlsTimeout();
        new AuthenticationRequestParameters((byte) 0);
        BuildConfig = (AuthenticationRequestParameters + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private ChallengeResult(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getDeviceData = getsdkreferencenumber;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r23, int r24, java.lang.String r25, int r26, boolean r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.ChallengeResult.b(int, int, java.lang.String, int, boolean, java.lang.Object[]):void");
    }

    public static void getSDKAppID() {
        getSDKAppID = 711855178;
    }

    public static void init$0() {
        $$a = new byte[]{41, 118, 37, -24};
        $$b = FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        getSDKTransactionID = (getSDKReferenceNumber + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
        atd.t.getSDKReferenceNumber getsdkreferencenumber = this.getDeviceData;
        Object[] objArr = new Object[1];
        b(Color.argb(0, 0, 0, 0) + 7, View.combineMeasuredStates(0, 0) + 248, "\u0002\ufff4\t\n\u0005\u0003\ufffe\u000e\t\ufffe\u0001\ufffe\ufff7\ufffe\b\ufffe\u000b\ufff4\u0007\u0004\t\ufff8\ufffa\u0001\ufffa\b\ufff4\ufff9\u0004�\t\ufffa", (Process.myPid() >> 22) + 32, true, objArr);
        String strAuthenticationRequestParameters = getsdkreferencenumber.AuthenticationRequestParameters(((String) objArr[0]).intern());
        if (strAuthenticationRequestParameters == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(strAuthenticationRequestParameters));
        getSDKReferenceNumber = (getSDKTransactionID + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        public static int AuthenticationRequestParameters;
        public static int getSDKTransactionID;

        private AuthenticationRequestParameters() {
        }

        public static int AuthenticationRequestParameters() {
            int i = getSDKTransactionID;
            int i2 = i % 7580119;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return AuthenticationRequestParameters;
            }
            int iMyPid = Process.myPid();
            AuthenticationRequestParameters = iMyPid;
            return iMyPid;
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeResult(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
    }
}
