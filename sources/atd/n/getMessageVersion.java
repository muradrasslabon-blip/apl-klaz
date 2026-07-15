package atd.n;

import android.os.Build;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getMessageVersion extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static char[] getSDKAppID = null;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID = 1;

    static {
        getSDKTransactionID();
        new getDeviceData((byte) 0);
        int i = getSDKTransactionID + 13;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static String AuthenticationRequestParameters() {
        AuthenticationRequestParameters = (getSDKReferenceNumber + 91) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String str = Build.PRODUCT;
        str.getClass();
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        AuthenticationRequestParameters = (getSDKReferenceNumber + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strM51constructorimpl;
    }

    public static void getSDKTransactionID() {
        getSDKAppID = new char[]{63377, 63409, 63410, 63436};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = AuthenticationRequestParameters + 25;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
            throw null;
        }
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        int i2 = AuthenticationRequestParameters + 99;
        getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return stringValueM50boximpl;
        }
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int AuthenticationRequestParameters;
        public static int getSDKReferenceNumber;

        private getDeviceData() {
        }

        public static int getSDKAppID() {
            int i = AuthenticationRequestParameters;
            int i2 = i % 7753369;
            AuthenticationRequestParameters = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            getSDKReferenceNumber = iFreeMemory;
            return iFreeMemory;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
