package atd.w;

import android.app.Application;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultTimeout extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static long getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 0;
    private static char getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        getSDKAppID();
        ViewConfiguration.getWindowTouchSlop();
        View.MeasureSpec.makeMeasureSpec(0, 0);
        new getSDKAppID((byte) 0);
        int i = getSDKEphemeralPublicKey + 83;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 44 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeResultTimeout(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKAppID() {
        getDeviceData = 4161449198316945483L;
        AuthenticationRequestParameters = -2038612665;
        getSDKReferenceNumber = (char) 15687;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        String mmsUserAgent;
        getSDKTransactionID = (getSDKAppID + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult == null || (mmsUserAgent = telephonyManagerChallengeResult.getMmsUserAgent()) == null) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            getSDKTransactionID = (getSDKAppID + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        }
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(mmsUserAgent));
        int i = getSDKAppID + 105;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return stringValueM50boximpl;
        }
        throw null;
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
