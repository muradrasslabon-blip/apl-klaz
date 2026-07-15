package atd.n;

import android.os.Build;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultCompleted extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static boolean AuthenticationRequestParameters = false;
    private static int ChallengeResult = 1;
    private static int ChallengeResultCancelled = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static boolean getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        TextUtils.lastIndexOf("", '0', 0);
        new getSDKAppID((byte) 0);
        int i = ChallengeResultCancelled + 3;
        getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static void AuthenticationRequestParameters() {
        getSDKTransactionID = new char[]{21831, 21846, 21851, 21844};
        getSDKAppID = 1286296838;
        AuthenticationRequestParameters = true;
        getSDKReferenceNumber = true;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getDeviceData + 7;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Build.getRadioVersion();
            throw null;
        }
        String radioVersion = Build.getRadioVersion();
        if (radioVersion == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        int i2 = getDeviceData + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
        ChallengeResult = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(radioVersion));
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        return stringValueM50boximpl;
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
