package atd.w;

import android.app.Application;
import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getErrorCode extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static long getSDKAppID = 0;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        getSDKTransactionID();
        ViewConfiguration.getWindowTouchSlop();
        new getSDKAppID((byte) 0);
        getDeviceData = (AuthenticationRequestParameters + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getErrorCode(Application application) {
        super(application);
        application.getClass();
    }

    private static boolean AuthenticationRequestParameters(String str) {
        int i = getSDKReferenceNumber;
        int i2 = i + 75;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKTransactionID = (i + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
        for (int i3 = i2 % 2 == 0 ? 1 : 0; i3 < str.length(); i3++) {
            if (!Character.isDigit(str.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    public static void getSDKTransactionID() {
        getSDKAppID = 1311978225161082434L;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r2 = this;
            android.telephony.TelephonyManager r2 = r2.ChallengeResult()
            if (r2 == 0) goto L43
            java.lang.String r2 = r2.getSimOperator()
            if (r2 == 0) goto L43
            int r0 = atd.w.getErrorCode.getSDKReferenceNumber
            int r0 = r0 + 73
            int r1 = r0 % 128
            atd.w.getErrorCode.getSDKTransactionID = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L21
            int r0 = r2.length()
            r1 = 111(0x6f, float:1.56E-43)
            if (r0 > r1) goto L37
            goto L28
        L21:
            int r0 = r2.length()
            r1 = 6
            if (r0 > r1) goto L37
        L28:
            boolean r0 = AuthenticationRequestParameters(r2)
            if (r0 == 0) goto L37
            int r0 = atd.w.getErrorCode.getSDKTransactionID
            int r0 = r0 + 87
            int r0 = r0 % 128
            atd.w.getErrorCode.getSDKReferenceNumber = r0
            goto L38
        L37:
            r2 = 0
        L38:
            if (r2 == 0) goto L43
            java.lang.String r2 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r2)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r2 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r2)
            return r2
        L43:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r2 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.getErrorCode.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }
}
