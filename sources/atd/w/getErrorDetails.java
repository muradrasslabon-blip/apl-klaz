package atd.w;

import android.app.Application;
import android.telephony.TelephonyManager;
import android.text.AndroidCharacter;
import android.view.KeyEvent;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getErrorDetails extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int ChallengeResult = 1;
    private static char getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    static {
        getSDKAppID();
        KeyEvent.keyCodeFromString("");
        AndroidCharacter.getMirror('0');
        new getSDKTransactionID((byte) 0);
        ChallengeResult = (getSDKReferenceNumber + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getErrorDetails(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKAppID() {
        getSDKTransactionID = new char[]{30962, 30855, 30966, 30967};
        getDeviceData = (char) 19806;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        String simCountryIso;
        getSDKAppID = (AuthenticationRequestParameters + 69) % UserVerificationMethods.USER_VERIFY_PATTERN;
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult != null && (simCountryIso = telephonyManagerChallengeResult.getSimCountryIso()) != null) {
            if (simCountryIso.length() == 2) {
                AuthenticationRequestParameters = (getSDKAppID + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } else {
                AuthenticationRequestParameters = (getSDKAppID + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
                simCountryIso = null;
            }
            if (simCountryIso != null) {
                int i = getSDKAppID + 41;
                AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 != 0) {
                    return DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(simCountryIso));
                }
                DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(simCountryIso));
                throw null;
            }
        }
        return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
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
