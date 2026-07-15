package atd.n;

import android.os.Build;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static char AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int ChallengeResultCancelled = 0;
    private static char getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static char getSDKAppID;
    private static char getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        ViewConfiguration.getScrollBarSize();
        new getSDKReferenceNumber((byte) 0);
        getMessageVersion = (ChallengeResultCancelled + 41) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void AuthenticationRequestParameters() {
        AuthenticationRequestParameters = (char) 51462;
        getSDKAppID = (char) 39625;
        getDeviceData = (char) 3187;
        getSDKReferenceNumber = (char) 43406;
    }

    private static String getSDKAppID() {
        String strM51constructorimpl;
        int i = BuildConfig + 13;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            String str = Build.BRAND;
            str.getClass();
            strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
            int i2 = 23 / 0;
        } else {
            String str2 = Build.BRAND;
            str2.getClass();
            strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str2);
        }
        BuildConfig = (getSDKTransactionID + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strM51constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = BuildConfig + 85;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
        }
        int i2 = 91 / 0;
        return DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        public static int getSDKAppID;
        public static int getSDKTransactionID;

        private getSDKReferenceNumber() {
        }

        public static int getDeviceData() {
            int i = getSDKTransactionID;
            int i2 = i % 8292493;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return getSDKAppID;
            }
            int i3 = (int) Runtime.getRuntime().totalMemory();
            getSDKAppID = i3;
            return i3;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }
}
