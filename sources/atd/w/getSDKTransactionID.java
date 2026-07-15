package atd.w;

import android.app.Application;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        ViewConfiguration.getGlobalActionKeyTimeout();
        new C0016getSDKTransactionID((byte) 0);
        int i = getDeviceData + 41;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getSDKTransactionID(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKReferenceNumber = new int[]{-1730266534, 2055384938, -1461212630, -841683413, 1834122459, 1463975006, -228017045, -143132904, 2012120394, -977052667, -1836442147, 751191198, 2023206708, 1355901587, -550887253, 99775932, 1281187798, 1263373731};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult == null) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            getSDKTransactionID = (AuthenticationRequestParameters + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        }
        DeviceParameterResult.Success.BooleanValue booleanValueM15boximpl = DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(telephonyManagerChallengeResult.hasIccCard()));
        int i = getSDKTransactionID + 81;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return booleanValueM15boximpl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: atd.w.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0016getSDKTransactionID {
        public static int getDeviceData;
        public static int getSDKReferenceNumber;

        private C0016getSDKTransactionID() {
        }

        public static int getSDKTransactionID() {
            int i = getSDKReferenceNumber;
            int i2 = i % 8086654;
            getSDKReferenceNumber = i + 1;
            if (i2 != 0) {
                return getDeviceData;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            getDeviceData = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public /* synthetic */ C0016getSDKTransactionID(byte b) {
            this();
        }
    }
}
