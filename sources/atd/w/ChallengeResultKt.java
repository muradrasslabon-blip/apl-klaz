package atd.w;

import android.app.Application;
import android.graphics.Color;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultKt extends InitializeResultSuccess {
    private static boolean AuthenticationRequestParameters = false;
    private static int BuildConfig = 1;
    private static int ChallengeResultCancelled = 1;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static boolean getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    static {
        getSDKTransactionID();
        Color.argb(0, 0, 0, 0);
        new AuthenticationRequestParameters((byte) 0);
        ChallengeResultCancelled = (getMessageVersion + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ChallengeResultKt(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = new char[]{21689, 21640, 21641};
        getSDKAppID = 1286296696;
        AuthenticationRequestParameters = true;
        getSDKReferenceNumber = true;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getDeviceData + 65;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0 && Build.VERSION.SDK_INT < 71) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        if (!getSDKEphemeralPublicKey()) {
            BuildConfig = (getDeviceData + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (!ChallengeResultCancelled()) {
                return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
            }
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult != null) {
            DeviceParameterResult.Success.IntValue intValueM36boximpl = DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(getSDKReferenceNumber(telephonyManagerChallengeResult)));
            BuildConfig = (getDeviceData + 21) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return intValueM36boximpl;
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        int i2 = BuildConfig + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return failure;
        }
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeResultKt(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }

    private static int getSDKReferenceNumber(TelephonyManager telephonyManager) {
        BuildConfig = (getDeviceData + 67) % UserVerificationMethods.USER_VERIFY_PATTERN;
        int dataNetworkType = telephonyManager.getDataNetworkType();
        getDeviceData = (BuildConfig + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return dataNetworkType;
    }
}
