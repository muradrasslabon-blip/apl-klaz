package atd.z;

import android.app.Application;
import android.net.wifi.WifiManager;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResult extends getErrorCode {
    private static int AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int ChallengeResultCancelled = 1;
    private static char getDeviceData;
    private static char getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;

    static {
        getSDKAppID();
        ViewConfiguration.getPressedStateDuration();
        new getSDKTransactionID((byte) 0);
        ChallengeResultCancelled = (getSDKEphemeralPublicKey + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ChallengeResult(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void getSDKAppID() {
        getSDKAppID = (char) 19112;
        getSDKTransactionID = (char) 14478;
        getSDKReferenceNumber = (char) 64847;
        getDeviceData = (char) 11591;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        if (!getSDKEphemeralPublicKey()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        WifiManager wifiManagerChallengeResult = ChallengeResult();
        if (wifiManagerChallengeResult == null) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            int i = AuthenticationRequestParameters + 93;
            BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                return failure;
            }
            throw null;
        }
        int i2 = BuildConfig + 83;
        AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        boolean zM16constructorimpl = DeviceParameterResult.Success.BooleanValue.m16constructorimpl(wifiManagerChallengeResult.isEnhancedPowerReportingSupported());
        if (i3 != 0) {
            DeviceParameterResult.Success.BooleanValue.m15boximpl(zM16constructorimpl);
            throw null;
        }
        DeviceParameterResult.Success.BooleanValue booleanValueM15boximpl = DeviceParameterResult.Success.BooleanValue.m15boximpl(zM16constructorimpl);
        AuthenticationRequestParameters = (BuildConfig + 65) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return booleanValueM15boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        private getSDKTransactionID() {
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeResult(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
