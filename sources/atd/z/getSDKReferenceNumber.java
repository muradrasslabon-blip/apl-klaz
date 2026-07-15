package atd.z;

import android.app.Application;
import android.net.wifi.WifiManager;
import android.os.Build;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber extends getErrorCode {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static char[] getSDKReferenceNumber = null;
    private static int getSDKTransactionID = 1;

    static {
        getSDKTransactionID();
        new getDeviceData((byte) 0);
        getSDKTransactionID = (getSDKAppID + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getSDKReferenceNumber(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKReferenceNumber = new char[]{63445, 63286, 63290, 63264};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        if (Build.VERSION.SDK_INT < 34) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        int i = AuthenticationRequestParameters + 39;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            ChallengeResult();
            throw null;
        }
        WifiManager wifiManagerChallengeResult = ChallengeResult();
        if (wifiManagerChallengeResult == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        getDeviceData = (AuthenticationRequestParameters + 9) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(wifiManagerChallengeResult.isDualBandSimultaneousSupported()));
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
