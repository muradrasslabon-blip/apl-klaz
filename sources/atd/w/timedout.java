package atd.w;

import android.app.Application;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.view.Gravity;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class timedout extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int getDeviceData = 0;
    private static char[] getSDKAppID = null;
    private static int getSDKReferenceNumber = 1;
    private static char getSDKTransactionID;

    static {
        getSDKTransactionID();
        Gravity.getAbsoluteGravity(0, 0);
        ExpandableListView.getPackedPositionGroup(0L);
        new getSDKAppID((byte) 0);
        int i = BuildConfig + 123;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 63 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public timedout(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKAppID = new char[]{30855, 30965, 30974, 30967};
        getSDKTransactionID = (char) 19806;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        getSDKReferenceNumber = (AuthenticationRequestParameters + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (Build.VERSION.SDK_INT < 28) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
            AuthenticationRequestParameters = (getSDKReferenceNumber + 69) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        AuthenticationRequestParameters = (getSDKReferenceNumber + 105) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(telephonyManagerChallengeResult.getSimCarrierId()));
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }
}
