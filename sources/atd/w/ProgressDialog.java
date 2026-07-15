package atd.w;

import android.app.Application;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ProgressDialog extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static char[] getSDKAppID = null;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID = 1;

    static {
        AuthenticationRequestParameters();
        new getSDKReferenceNumber((byte) 0);
        AuthenticationRequestParameters = (getSDKTransactionID + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ProgressDialog(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getSDKAppID = new char[]{63408, 63482, 63457, 63457};
    }

    private static String getSDKAppID(TelephonyManager telephonyManager) {
        int i = getSDKReferenceNumber + 51;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        String voiceMailNumber = telephonyManager.getVoiceMailNumber();
        if (i2 != 0) {
            int i3 = 79 / 0;
        }
        int i4 = getDeviceData + 21;
        getSDKReferenceNumber = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 != 0) {
            return voiceMailNumber;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (ChallengeResultCancelled() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
    
        return new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        if (ChallengeResultCancelled() == false) goto L11;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r2 = this;
            boolean r0 = r2.getSDKEphemeralPublicKey()
            if (r0 != 0) goto L2b
            int r0 = atd.w.ProgressDialog.getDeviceData
            int r0 = r0 + 75
            int r1 = r0 % 128
            atd.w.ProgressDialog.getSDKReferenceNumber = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L1d
            boolean r0 = r2.ChallengeResultCancelled()
            r1 = 89
            int r1 = r1 / 0
            if (r0 != 0) goto L2b
            goto L23
        L1d:
            boolean r0 = r2.ChallengeResultCancelled()
            if (r0 != 0) goto L2b
        L23:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r2 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.MISSING_PERMISSION
            r2.<init>(r0)
            return r2
        L2b:
            android.telephony.TelephonyManager r2 = r2.ChallengeResult()
            if (r2 == 0) goto L59
            int r0 = atd.w.ProgressDialog.getDeviceData
            int r0 = r0 + 109
            int r1 = r0 % 128
            atd.w.ProgressDialog.getSDKReferenceNumber = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L54
            java.lang.String r2 = getSDKAppID(r2)
            if (r2 == 0) goto L59
            java.lang.String r2 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r2)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r2 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r2)
            int r0 = atd.w.ProgressDialog.getSDKReferenceNumber
            int r0 = r0 + 91
            int r0 = r0 % 128
            atd.w.ProgressDialog.getDeviceData = r0
            return r2
        L54:
            getSDKAppID(r2)
            r2 = 0
            throw r2
        L59:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r2 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.ProgressDialog.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        public static int getSDKAppID;
        public static int getSDKReferenceNumber;

        private getSDKReferenceNumber() {
        }

        public static int getDeviceData() {
            int i = getSDKAppID;
            int i2 = i % 8573040;
            getSDKAppID = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            getSDKReferenceNumber = iElapsedRealtime;
            return iElapsedRealtime;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }

    public /* synthetic */ ProgressDialog(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
