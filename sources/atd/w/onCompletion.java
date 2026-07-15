package atd.w;

import android.app.Application;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class onCompletion extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static char[] getDeviceData = null;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        AuthenticationRequestParameters();
        new getSDKTransactionID((byte) 0);
        int i = getSDKReferenceNumber + 75;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 36 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public onCompletion(Application application) {
        super(application);
        application.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getDeviceData = new char[]{63407, 63415, 63423, 63423};
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r3 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r3 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        r0 = atd.w.onCompletion.getSDKAppID + 33;
        atd.w.onCompletion.AuthenticationRequestParameters = r0 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
        r0 = r0 % 2;
        r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        return com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        throw null;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r3 = this;
            int r0 = atd.w.onCompletion.AuthenticationRequestParameters
            int r0 = r0 + 81
            int r1 = r0 % 128
            atd.w.onCompletion.getSDKAppID = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L5f
            boolean r0 = r3.getMessageVersion()
            if (r0 == 0) goto L1b
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        L1b:
            android.telephony.TelephonyManager r3 = r3.ChallengeResult()
            if (r3 == 0) goto L57
            int r0 = atd.w.onCompletion.AuthenticationRequestParameters
            int r0 = r0 + 107
            int r2 = r0 % 128
            atd.w.onCompletion.getSDKAppID = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L38
            java.lang.String r3 = r3.getNetworkOperatorName()
            r0 = 23
            int r0 = r0 / 0
            if (r3 == 0) goto L57
            goto L3e
        L38:
            java.lang.String r3 = r3.getNetworkOperatorName()
            if (r3 == 0) goto L57
        L3e:
            int r0 = atd.w.onCompletion.getSDKAppID
            int r0 = r0 + 33
            int r2 = r0 % 128
            atd.w.onCompletion.AuthenticationRequestParameters = r2
            int r0 = r0 % 2
            java.lang.String r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r3)
            if (r0 == 0) goto L53
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3)
            return r3
        L53:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3)
            throw r1
        L57:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        L5f:
            r3.getMessageVersion()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.onCompletion.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        private getSDKTransactionID() {
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }
}
