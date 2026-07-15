package atd.w;

import android.app.Application;
import android.telephony.TelephonyManager;
import android.view.View;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class runtimeError extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static long getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        AuthenticationRequestParameters();
        View.resolveSize(0, 0);
        new AuthenticationRequestParameters((byte) 0);
        int i = getDeviceData + 75;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public runtimeError(Application application) {
        super(application);
        application.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = -1926926366972712510L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKAppID + 37;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            ChallengeResult();
            throw null;
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        getSDKAppID = (AuthenticationRequestParameters + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.IntValue intValueM36boximpl = DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(telephonyManagerChallengeResult.getPhoneType()));
        getSDKAppID = (AuthenticationRequestParameters + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return intValueM36boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }
}
