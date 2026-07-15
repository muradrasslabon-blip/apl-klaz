package atd.w;

import android.app.Application;
import android.telephony.TelephonyManager;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getErrorDescription extends InitializeResultSuccess {
    private static char[] AuthenticationRequestParameters = null;
    private static int getDeviceData = 1;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        new getSDKReferenceNumber((byte) 0);
        int i = getSDKAppID + 79;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 35 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getErrorDescription(Application application) {
        super(application);
        application.getClass();
    }

    public static void AuthenticationRequestParameters() {
        AuthenticationRequestParameters = new char[]{63407, 63415, 63423, 63419};
    }

    private static String getSDKAppID(TelephonyManager telephonyManager) {
        int i = getDeviceData + 71;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return telephonyManager.getSimSerialNumber();
        }
        telephonyManager.getSimSerialNumber();
        throw null;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        String sDKAppID;
        getDeviceData = (getSDKTransactionID + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
        try {
            TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
            DeviceParameterResult failure = (telephonyManagerChallengeResult == null || (sDKAppID = getSDKAppID(telephonyManagerChallengeResult)) == null) ? new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK) : DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(sDKAppID));
            getDeviceData = (getSDKTransactionID + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        } catch (SecurityException unused) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        public static int getDeviceData;
        public static int getSDKReferenceNumber;

        private getSDKReferenceNumber() {
        }

        public static int getSDKTransactionID() {
            int i = getSDKReferenceNumber;
            int i2 = i % 6815000;
            getSDKReferenceNumber = i + 1;
            if (i2 != 0) {
                return getDeviceData;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            getDeviceData = iMaxMemory;
            return iMaxMemory;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }
}
