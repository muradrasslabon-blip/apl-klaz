package atd.k;

import android.app.Application;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeStatusHandler extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int BuildConfig = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static char[] getSDKTransactionID;
    private final Application AuthenticationRequestParameters;

    static {
        getSDKAppID();
        new getSDKReferenceNumber((byte) 0);
        getSDKReferenceNumber = (BuildConfig + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public ChallengeStatusHandler(Application application) {
        application.getClass();
        this.AuthenticationRequestParameters = application;
    }

    private String AuthenticationRequestParameters() {
        int i = getSDKAppID + 43;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        String packageName = this.AuthenticationRequestParameters.getPackageName();
        packageName.getClass();
        if (i2 == 0) {
            return DeviceParameterResult.Success.StringValue.m51constructorimpl(packageName);
        }
        DeviceParameterResult.Success.StringValue.m51constructorimpl(packageName);
        throw null;
    }

    public static void getSDKAppID() {
        getSDKTransactionID = new char[]{63406, 63414, 63423, 63421};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getDeviceData = (getSDKAppID + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        getDeviceData = (getSDKAppID + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        private getSDKReferenceNumber() {
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }
}
