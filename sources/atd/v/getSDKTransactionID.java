package atd.v;

import android.app.Application;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebSettings;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int ChallengeResult = 0;
    private static int ChallengeResultCancelled = 1;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static byte[] getSDKTransactionID;
    private final Application getDeviceData;

    static {
        getSDKTransactionID();
        ViewConfiguration.getKeyRepeatTimeout();
        ViewConfiguration.getTapTimeout();
        ViewConfiguration.getLongPressTimeout();
        ViewConfiguration.getJumpTapTimeout();
        View.resolveSize(0, 0);
        new C0015getSDKTransactionID((byte) 0);
        ChallengeResult = (BuildConfig + 97) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public getSDKTransactionID(Application application) {
        application.getClass();
        this.getDeviceData = application;
    }

    private String AuthenticationRequestParameters() {
        int i = ChallengeResultCancelled + 123;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        String defaultUserAgent = WebSettings.getDefaultUserAgent(this.getDeviceData);
        defaultUserAgent.getClass();
        if (i2 != 0) {
            DeviceParameterResult.Success.StringValue.m51constructorimpl(defaultUserAgent);
            throw null;
        }
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(defaultUserAgent);
        getMessageVersion = (ChallengeResultCancelled + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strM51constructorimpl;
    }

    public static void getSDKTransactionID() {
        getSDKReferenceNumber = 916809523;
        getSDKAppID = 829166691;
        AuthenticationRequestParameters = 1657723896;
        getSDKTransactionID = new byte[]{-9, -15, 3, 35};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getMessageVersion = (ChallengeResultCancelled + 91) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        ChallengeResultCancelled = (getMessageVersion + 113) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: renamed from: atd.v.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0015getSDKTransactionID {
        private C0015getSDKTransactionID() {
        }

        public /* synthetic */ C0015getSDKTransactionID(byte b) {
            this();
        }
    }
}
