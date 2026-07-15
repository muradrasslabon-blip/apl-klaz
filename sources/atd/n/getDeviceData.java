package atd.n;

import android.os.Build;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 1;
    private static int[] getDeviceData = null;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        ViewConfiguration.getMinimumFlingVelocity();
        new AuthenticationRequestParameters((byte) 0);
        getSDKTransactionID = (AuthenticationRequestParameters + 123) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private static String AuthenticationRequestParameters() {
        int i = getSDKAppID + 83;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            String str = Build.DEVICE;
            str.getClass();
            DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
            throw null;
        }
        String str2 = Build.DEVICE;
        str2.getClass();
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str2);
        int i2 = getSDKReferenceNumber + 15;
        getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return strM51constructorimpl;
        }
        throw null;
    }

    public static void getSDKTransactionID() {
        getDeviceData = new int[]{-1714217140, 501632951, 1199105284, 1176426563, 1490430045, -1117475174, 2023132104, 1154911931, 454782822, -2128159107, -1186892559, 1596068558, 861026731, -781830127, 1640209748, -783473226, 1510952423, 569777599};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKReferenceNumber + 65;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        }
        DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        public static int AuthenticationRequestParameters;
        public static int getSDKTransactionID;

        private AuthenticationRequestParameters() {
        }

        public static int getSDKTransactionID() {
            int i = getSDKTransactionID;
            int i2 = i % 6079979;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return AuthenticationRequestParameters;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            AuthenticationRequestParameters = iMaxMemory;
            return iMaxMemory;
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }
}
