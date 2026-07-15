package atd.z;

import android.app.Application;
import android.graphics.Color;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Process;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData extends getErrorCode {
    private static char AuthenticationRequestParameters = 0;
    private static int BuildConfig = 0;
    private static int ChallengeResult = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static long getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        Process.getThreadPriority(0);
        Color.rgb(0, 0, 0);
        new C0018getDeviceData((byte) 0);
        BuildConfig = (ChallengeResult + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private getDeviceData(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getSDKTransactionID = 1905653906042338631L;
        getSDKAppID = -2038612665;
        AuthenticationRequestParameters = (char) 54333;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        WifiInfo connectionInfo;
        int i = getSDKReferenceNumber + 47;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            getSDKEphemeralPublicKey();
            throw null;
        }
        if (!getSDKEphemeralPublicKey()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        WifiManager wifiManagerChallengeResult = ChallengeResult();
        if (wifiManagerChallengeResult != null && (connectionInfo = wifiManagerChallengeResult.getConnectionInfo()) != null) {
            getDeviceData = (getSDKReferenceNumber + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
            String bssid = connectionInfo.getBSSID();
            if (bssid != null) {
                int i2 = getDeviceData + 61;
                getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i3 = i2 % 2;
                String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(bssid);
                if (i3 != 0) {
                    return DeviceParameterResult.Success.StringValue.m50boximpl(strM51constructorimpl);
                }
                DeviceParameterResult.Success.StringValue.m50boximpl(strM51constructorimpl);
                throw null;
            }
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        getSDKReferenceNumber = (getDeviceData + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return failure;
    }

    /* JADX INFO: renamed from: atd.z.getDeviceData$getDeviceData, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0018getDeviceData {
        private C0018getDeviceData() {
        }

        public /* synthetic */ C0018getDeviceData(byte b) {
            this();
        }
    }

    public /* synthetic */ getDeviceData(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
