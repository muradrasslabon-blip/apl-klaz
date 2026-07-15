package atd.n;

import android.os.Build;
import android.os.SystemClock;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static char AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static char getDeviceData = 0;
    private static int getMessageVersion = 0;
    private static char getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static char getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        SystemClock.uptimeMillis();
        new getDeviceData((byte) 0);
        int i = getMessageVersion + 97;
        getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static String AuthenticationRequestParameters() {
        BuildConfig = (getSDKTransactionID + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String str = Build.BOARD;
        str.getClass();
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        int i = BuildConfig + 11;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return strM51constructorimpl;
        }
        throw null;
    }

    public static void getSDKTransactionID() {
        getSDKReferenceNumber = (char) 34281;
        AuthenticationRequestParameters = (char) 35930;
        getSDKAppID = (char) 2162;
        getDeviceData = (char) 3643;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        BuildConfig = (getSDKTransactionID + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        getSDKTransactionID = (BuildConfig + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int AuthenticationRequestParameters;
        public static int getDeviceData;

        private getDeviceData() {
        }

        public static int getSDKReferenceNumber() {
            int i = getDeviceData;
            int i2 = i % 5878329;
            getDeviceData = i + 1;
            if (i2 != 0) {
                return AuthenticationRequestParameters;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            AuthenticationRequestParameters = iMaxMemory;
            return iMaxMemory;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
