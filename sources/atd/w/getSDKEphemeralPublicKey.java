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
public final class getSDKEphemeralPublicKey extends InitializeResultSuccess {
    private static char AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static char getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;

    static {
        getSDKAppID();
        ViewConfiguration.getGlobalActionKeyTimeout();
        new getSDKReferenceNumber((byte) 0);
        BuildConfig = (getSDKEphemeralPublicKey + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getSDKEphemeralPublicKey(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = (char) 3197;
        getSDKReferenceNumber = (char) 17194;
        getSDKTransactionID = (char) 60845;
        getDeviceData = (char) 18291;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        if (Build.VERSION.SDK_INT >= 35) {
            TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
            if (telephonyManagerChallengeResult != null) {
                return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(telephonyManagerChallengeResult.isDeviceVoiceCapable()));
            }
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            getMessageVersion = (getSDKAppID + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        }
        int i = getMessageVersion + 113;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            ChallengeResult();
            throw null;
        }
        TelephonyManager telephonyManagerChallengeResult2 = ChallengeResult();
        if (telephonyManagerChallengeResult2 != null) {
            return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(telephonyManagerChallengeResult2.isVoiceCapable()));
        }
        DeviceParameterResult.Failure failure2 = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        getSDKAppID = (getMessageVersion + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return failure2;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        private getSDKReferenceNumber() {
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }
}
