package atd.w;

import android.app.Application;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class InitializeResultKt extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResultCancelled = 1;
    private static long getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    static {
        getSDKTransactionID();
        ExpandableListView.getPackedPositionForChild(0, 0);
        SystemClock.currentThreadTimeMillis();
        ViewConfiguration.getTapTimeout();
        new AuthenticationRequestParameters((byte) 0);
        int i = ChallengeResultCancelled + 31;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private InitializeResultKt(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = new char[]{62543, 60978, 49191, 47635};
        getDeviceData = 511062860109311490L;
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
            int r0 = atd.w.InitializeResultKt.getSDKReferenceNumber
            int r0 = r0 + 71
            int r1 = r0 % 128
            atd.w.InitializeResultKt.getSDKAppID = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L1d
            boolean r0 = r2.ChallengeResultCancelled()
            r1 = 62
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
            if (r2 == 0) goto L61
            int r0 = atd.w.InitializeResultKt.getSDKReferenceNumber
            int r0 = r0 + 95
            int r0 = r0 % 128
            atd.w.InitializeResultKt.getSDKAppID = r0
            java.lang.String r2 = getSDKTransactionID(r2)
            if (r2 == 0) goto L61
            int r0 = atd.w.InitializeResultKt.getSDKReferenceNumber
            int r0 = r0 + 45
            int r1 = r0 % 128
            atd.w.InitializeResultKt.getSDKAppID = r1
            int r0 = r0 % 2
            java.lang.String r2 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r2)
            if (r0 == 0) goto L5c
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r2 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r2)
            int r0 = atd.w.InitializeResultKt.getSDKAppID
            int r0 = r0 + 49
            int r0 = r0 % 128
            atd.w.InitializeResultKt.getSDKReferenceNumber = r0
            return r2
        L5c:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r2)
            r2 = 0
            throw r2
        L61:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r2 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.InitializeResultKt.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ InitializeResultKt(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }

    private static String getSDKTransactionID(TelephonyManager telephonyManager) {
        getSDKAppID = (getSDKReferenceNumber + 65) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String voiceMailAlphaTag = telephonyManager.getVoiceMailAlphaTag();
        getSDKAppID = (getSDKReferenceNumber + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return voiceMailAlphaTag;
    }
}
