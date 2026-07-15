package atd.m;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber extends getSDKAppID {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResult = 1;
    private static int ChallengeResultCancelled = 1;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static byte[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        TextUtils.indexOf((CharSequence) "", '0');
        TypedValue.complexToFloat(0);
        Drawable.resolveOpacity(0, 0);
        MotionEvent.axisFromString("");
        SystemClock.uptimeMillis();
        new AuthenticationRequestParameters((byte) 0);
        getMessageVersion = (ChallengeResultCancelled + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getSDKReferenceNumber(Application application) {
        super(application);
        application.getClass();
    }

    private float AuthenticationRequestParameters() {
        AuthenticationRequestParameters = (ChallengeResult + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
        float fM30constructorimpl = DeviceParameterResult.Success.FloatValue.m30constructorimpl(getSDKAppID().xdpi);
        ChallengeResult = (AuthenticationRequestParameters + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return fM30constructorimpl;
    }

    public static void getSDKTransactionID() {
        getSDKAppID = 1174428442;
        getDeviceData = 829166719;
        getSDKTransactionID = -1836163875;
        getSDKReferenceNumber = new byte[]{9, 8, 122, 35};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = AuthenticationRequestParameters + 113;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        float fAuthenticationRequestParameters = AuthenticationRequestParameters();
        if (i2 == 0) {
            DeviceParameterResult.Success.FloatValue.m29boximpl(fAuthenticationRequestParameters);
            throw null;
        }
        DeviceParameterResult.Success.FloatValue floatValueM29boximpl = DeviceParameterResult.Success.FloatValue.m29boximpl(fAuthenticationRequestParameters);
        int i3 = ChallengeResult + 93;
        AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return floatValueM29boximpl;
        }
        throw null;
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
