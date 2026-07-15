package atd.m;

import android.app.Application;
import android.graphics.Color;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static int getSDKReferenceNumber;
    private static long getSDKTransactionID;
    private final Application getDeviceData;

    static {
        AuthenticationRequestParameters();
        Color.alpha(0);
        new AuthenticationRequestParameters((byte) 0);
        getSDKReferenceNumber = (getSDKEphemeralPublicKey + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public getSDKTransactionID(Application application) {
        application.getClass();
        this.getDeviceData = application;
    }

    public static void AuthenticationRequestParameters() {
        getSDKTransactionID = 7668130657608445959L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        Integer numValueOf = Integer.valueOf(this.getDeviceData.getResources().getConfiguration().densityDpi);
        if (numValueOf.intValue() >= 0) {
            int i = getSDKAppID + 105;
            AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                throw null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        AuthenticationRequestParameters = (getSDKAppID + 35) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(numValueOf.intValue()));
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }
}
