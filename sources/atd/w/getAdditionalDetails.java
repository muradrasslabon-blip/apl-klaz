package atd.w;

import android.app.Application;
import android.telephony.TelephonyManager;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getAdditionalDetails extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static char[] getSDKTransactionID;

    static {
        getSDKAppID();
        new getDeviceData((byte) 0);
        int i = getSDKReferenceNumber + FacebookMediationAdapter.ERROR_NULL_CONTEXT;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getAdditionalDetails(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKAppID() {
        getSDKTransactionID = new char[]{63442, 63293, 63269, 63266};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        String mmsUAProfUrl;
        getDeviceData = (AuthenticationRequestParameters + 21) % UserVerificationMethods.USER_VERIFY_PATTERN;
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult == null || (mmsUAProfUrl = telephonyManagerChallengeResult.getMmsUAProfUrl()) == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        int i = AuthenticationRequestParameters + 71;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(mmsUAProfUrl);
        if (i2 != 0) {
            DeviceParameterResult.Success.StringValue.m50boximpl(strM51constructorimpl);
            throw null;
        }
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(strM51constructorimpl);
        int i3 = AuthenticationRequestParameters + 65;
        getDeviceData = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return stringValueM50boximpl;
        }
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
