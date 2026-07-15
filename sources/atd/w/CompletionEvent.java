package atd.w;

import android.app.Application;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class CompletionEvent extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static long getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        AuthenticationRequestParameters();
        ViewConfiguration.getLongPressTimeout();
        new AuthenticationRequestParameters((byte) 0);
        int i = getDeviceData + FacebookMediationAdapter.ERROR_NULL_CONTEXT;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CompletionEvent(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = -4830364553950993891L;
    }

    private static boolean getSDKTransactionID(TelephonyManager telephonyManager) {
        int i = getSDKTransactionID + 63;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        boolean zIsPremiumCapabilityAvailableForPurchase = telephonyManager.isPremiumCapabilityAvailableForPurchase(i % 2 != 0 ? 29 : 34);
        getSDKTransactionID = (getSDKAppID + 113) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return zIsPremiumCapabilityAvailableForPurchase;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        getSDKAppID = (getSDKTransactionID + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (Build.VERSION.SDK_INT < 34) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        if (!BuildConfig()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult != null) {
            getSDKAppID = (getSDKTransactionID + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(getSDKTransactionID(telephonyManagerChallengeResult)));
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        getSDKAppID = (getSDKTransactionID + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return failure;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ CompletionEvent(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
