package atd.w;

import android.app.Application;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResultCancelled = 1;
    private static int getDeviceData = 1;
    private static int getMessageVersion;
    private static long getSDKAppID;
    private static int getSDKReferenceNumber;
    private static char getSDKTransactionID;

    static {
        getSDKTransactionID();
        TextUtils.getOffsetAfter("", 0);
        ViewConfiguration.getTapTimeout();
        new getSDKAppID((byte) 0);
        int i = getMessageVersion + 7;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationRequestParameters(Application application) {
        super(application);
        application.getClass();
    }

    private static String AuthenticationRequestParameters(TelephonyManager telephonyManager) {
        int i = getSDKReferenceNumber + 99;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            telephonyManager.getPhoneType();
            throw null;
        }
        int phoneType = telephonyManager.getPhoneType();
        if (phoneType == 1) {
            return telephonyManager.getImei();
        }
        if (phoneType != 2) {
            getSDKReferenceNumber = (getDeviceData + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return null;
        }
        String meid = telephonyManager.getMeid();
        getSDKReferenceNumber = (getDeviceData + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return meid;
    }

    private static String getDeviceData(TelephonyManager telephonyManager) {
        getSDKReferenceNumber = (getDeviceData + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String deviceId = telephonyManager.getDeviceId();
        int i = getSDKReferenceNumber + 125;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 99 / 0;
        }
        return deviceId;
    }

    public static void getSDKTransactionID() {
        getSDKAppID = -4265277791347268114L;
        AuthenticationRequestParameters = -2038612665;
        getSDKTransactionID = (char) 15687;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        getDeviceData = (getSDKReferenceNumber + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
        try {
            String strAuthenticationRequestParameters = null;
            if (Build.VERSION.SDK_INT < 26) {
                TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
                if (telephonyManagerChallengeResult != null) {
                    strAuthenticationRequestParameters = getDeviceData(telephonyManagerChallengeResult);
                }
            } else {
                TelephonyManager telephonyManagerChallengeResult2 = ChallengeResult();
                if (telephonyManagerChallengeResult2 != null) {
                    int i = getSDKReferenceNumber + 85;
                    getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i % 2 == 0) {
                        AuthenticationRequestParameters(telephonyManagerChallengeResult2);
                        throw null;
                    }
                    strAuthenticationRequestParameters = AuthenticationRequestParameters(telephonyManagerChallengeResult2);
                }
            }
            if (strAuthenticationRequestParameters != null) {
                return DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(strAuthenticationRequestParameters));
            }
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            getSDKReferenceNumber = (getDeviceData + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        } catch (SecurityException unused) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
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
