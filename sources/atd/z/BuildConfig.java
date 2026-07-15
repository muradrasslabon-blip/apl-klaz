package atd.z;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.room.coroutines.f;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class BuildConfig extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static long getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final getTransactionID AuthenticationRequestParameters;

    static {
        AuthenticationRequestParameters();
        Drawable.resolveOpacity(0, 0);
        new AuthenticationRequestParameters((byte) 0);
        int i = getSDKTransactionID + 115;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private BuildConfig(Application application, getTransactionID gettransactionid) {
        application.getClass();
        gettransactionid.getClass();
        this.AuthenticationRequestParameters = gettransactionid;
    }

    public static void AuthenticationRequestParameters() {
        getDeviceData = 892877642386480075L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKAppID + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0 && Build.VERSION.SDK_INT < 30) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        Boolean deviceData = this.AuthenticationRequestParameters.getDeviceData();
        if (deviceData != null) {
            getSDKAppID = (getSDKReferenceNumber + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return f.i(deviceData);
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        getSDKAppID = (getSDKReferenceNumber + 123) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return failure;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ BuildConfig(Application application) {
        this(application, new protocolError(application));
    }
}
