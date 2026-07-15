package atd.n;

import android.os.Build;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber = 1;
    private static long getSDKTransactionID;

    static {
        getSDKTransactionID();
        ViewConfiguration.getMinimumFlingVelocity();
        new getSDKAppID((byte) 0);
        getSDKAppID = (getDeviceData + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private static String getSDKAppID() {
        int i = AuthenticationRequestParameters + 5;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            String str = Build.BOOTLOADER;
            str.getClass();
            return DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        }
        String str2 = Build.BOOTLOADER;
        str2.getClass();
        DeviceParameterResult.Success.StringValue.m51constructorimpl(str2);
        throw null;
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = -3763462876718700934L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        AuthenticationRequestParameters = (getSDKReferenceNumber + 15) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
        AuthenticationRequestParameters = (getSDKReferenceNumber + 29) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        public static int getDeviceData;
        public static int getSDKReferenceNumber;

        private getSDKAppID() {
        }

        public static int getSDKAppID() {
            int i = getDeviceData;
            int i2 = i % 5866434;
            getDeviceData = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            getSDKReferenceNumber = iFreeMemory;
            return iFreeMemory;
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }
}
