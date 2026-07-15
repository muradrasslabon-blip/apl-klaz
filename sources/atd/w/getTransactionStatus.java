package atd.w;

import android.app.Application;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getTransactionStatus extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static char[] getSDKReferenceNumber = null;
    private static int getSDKTransactionID = 1;

    static {
        getSDKTransactionID();
        new getSDKAppID((byte) 0);
        AuthenticationRequestParameters = (getDeviceData + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private getTransactionStatus(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKReferenceNumber = new char[]{63407, 63414, 63421, 63420};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKTransactionID + 125;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0 ? Build.VERSION.SDK_INT < 29 : Build.VERSION.SDK_INT < 53) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        if (!getSDKEphemeralPublicKey()) {
            getSDKAppID = (getSDKTransactionID + 35) % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (!ChallengeResultCancelled()) {
                return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
            }
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult != null) {
            int i2 = getSDKTransactionID + 119;
            getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            Integer num = null;
            if (i2 % 2 != 0) {
                getSDKReferenceNumber(telephonyManagerChallengeResult);
                throw null;
            }
            Integer numValueOf = Integer.valueOf(getSDKReferenceNumber(telephonyManagerChallengeResult));
            int iIntValue = numValueOf.intValue();
            if (iIntValue >= 0) {
                int i3 = getSDKTransactionID;
                int i4 = i3 + 69;
                getSDKAppID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i4 % 2 == 0 ? iIntValue < 3 : iIntValue < 3) {
                    getSDKAppID = (i3 + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    num = numValueOf;
                }
            }
            if (num != null) {
                int i5 = getSDKAppID + 27;
                getSDKTransactionID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i5 % 2 != 0) {
                    return DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(num.intValue()));
                }
                int i6 = 10 / 0;
                return DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(num.intValue()));
            }
        }
        return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }

    public /* synthetic */ getTransactionStatus(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }

    private static int getSDKReferenceNumber(TelephonyManager telephonyManager) {
        getSDKTransactionID = (getSDKAppID + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
        int iIsMultiSimSupported = telephonyManager.isMultiSimSupported();
        int i = getSDKTransactionID + 29;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 50 / 0;
        }
        return iIsMultiSimSupported;
    }
}
