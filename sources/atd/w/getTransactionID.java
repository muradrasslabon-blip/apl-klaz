package atd.w;

import android.app.Application;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getTransactionID extends InitializeResultSuccess {
    private static int[] AuthenticationRequestParameters = null;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        getSDKAppID();
        TextUtils.indexOf("", "");
        new getDeviceData((byte) 0);
        getDeviceData = (getSDKTransactionID + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getTransactionID(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = new int[]{-794777128, 322383858, 1695109053, 1106990424, 1707632383, 1864356985, 20245933, -1179384577, -1668792543, -1305205074, -1569448019, -2109899402, -1437127476, 396637500, -113525561, -1536913200, 1857829271, 1941807408};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        DeviceParameterResult failure;
        int i;
        String simOperatorName;
        getSDKAppID = (getSDKReferenceNumber + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult != null && (simOperatorName = telephonyManagerChallengeResult.getSimOperatorName()) != null) {
            failure = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(simOperatorName));
            int i2 = getSDKAppID + 33;
            getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            i = i2 % 2 != 0 ? 29 : 86;
            return failure;
        }
        failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        int i3 = getSDKAppID + 113;
        getSDKReferenceNumber = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return failure;
        }
        int i4 = i / 0;
        return failure;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int getSDKAppID;
        public static int getSDKReferenceNumber;

        private getDeviceData() {
        }

        public static int getSDKAppID() {
            int i = getSDKAppID;
            int i2 = i % 6281047;
            getSDKAppID = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int iMyUid = Process.myUid();
            getSDKReferenceNumber = iMyUid;
            return iMyUid;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
