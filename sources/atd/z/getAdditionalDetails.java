package atd.z;

import android.app.Application;
import android.graphics.Color;
import android.net.wifi.WifiManager;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getAdditionalDetails extends getErrorCode {
    private static boolean AuthenticationRequestParameters = false;
    private static int BuildConfig = 1;
    private static int ChallengeResultCancelled = 1;
    private static char[] getDeviceData;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static boolean getSDKTransactionID;

    static {
        getSDKTransactionID();
        Color.alpha(0);
        new AuthenticationRequestParameters((byte) 0);
        getSDKEphemeralPublicKey = (BuildConfig + 65) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private getAdditionalDetails(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void getSDKTransactionID() {
        getDeviceData = new char[]{21657, 21608, 21615, 21613};
        getSDKReferenceNumber = 1286296664;
        AuthenticationRequestParameters = true;
        getSDKTransactionID = true;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        getSDKAppID = (ChallengeResultCancelled + 35) % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (!getSDKEphemeralPublicKey()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        WifiManager wifiManagerChallengeResult = ChallengeResult();
        if (wifiManagerChallengeResult != null) {
            getSDKAppID = (ChallengeResultCancelled + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(wifiManagerChallengeResult.isP2pSupported()));
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        ChallengeResultCancelled = (getSDKAppID + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return failure;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        public static int getDeviceData;
        public static int getSDKReferenceNumber;

        private AuthenticationRequestParameters() {
        }

        public static int getSDKTransactionID() {
            int i = getSDKReferenceNumber;
            int i2 = i % 6371639;
            getSDKReferenceNumber = i + 1;
            if (i2 != 0) {
                return getDeviceData;
            }
            int i3 = (int) Runtime.getRuntime().totalMemory();
            getDeviceData = i3;
            return i3;
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ getAdditionalDetails(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
