package atd.z;

import android.app.Application;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeStatusReceiver extends getErrorCode {
    private static byte[] AuthenticationRequestParameters = null;
    private static int ChallengeResult = 1;
    private static int ChallengeResultCancelled = 0;
    private static int getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKTransactionID;
    private final completed getSDKReferenceNumber;

    static {
        AuthenticationRequestParameters();
        KeyEvent.getModifierMetaStateMask();
        View.MeasureSpec.getMode(0);
        ViewConfiguration.getWindowTouchSlop();
        ViewConfiguration.getTapTimeout();
        ViewConfiguration.getLongPressTimeout();
        new getDeviceData((byte) 0);
        int i = ChallengeResultCancelled + 5;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 22 / 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ChallengeStatusReceiver(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters, completed completedVar) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
        completedVar.getClass();
        this.getSDKReferenceNumber = completedVar;
    }

    public static void AuthenticationRequestParameters() {
        getSDKAppID = 1239395837;
        getSDKTransactionID = 829166619;
        getDeviceData = 1679535863;
        AuthenticationRequestParameters = new byte[]{-17, 39, 32, -45};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKEphemeralPublicKey + 63;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0 ? Build.VERSION.SDK_INT < 29 : Build.VERSION.SDK_INT < 54) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        if (!getSDKEphemeralPublicKey()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        String strAuthenticationRequestParameters = this.getSDKReferenceNumber.AuthenticationRequestParameters();
        if (strAuthenticationRequestParameters == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        int i2 = ChallengeResult + 41;
        getSDKEphemeralPublicKey = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(strAuthenticationRequestParameters));
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeStatusReceiver(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application), new CompletionEvent(application));
    }
}
