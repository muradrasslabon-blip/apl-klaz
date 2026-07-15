package atd.m;

import android.app.Application;
import android.media.AudioTrack;
import android.view.View;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends getSDKAppID {
    private static int AuthenticationRequestParameters = 0;
    private static char[] getDeviceData = null;
    private static int getMessageVersion = 1;
    private static char getSDKAppID = 0;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        AuthenticationRequestParameters();
        View.MeasureSpec.getMode(0);
        AudioTrack.getMaxVolume();
        new getDeviceData((byte) 0);
        AuthenticationRequestParameters = (getMessageVersion + 35) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationRequestParameters(Application application) {
        super(application);
        application.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getDeviceData = new char[]{30967, 30855, 30960, 30965};
        getSDKAppID = (char) 19806;
    }

    private float getSDKTransactionID() {
        int i = getSDKReferenceNumber + 69;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        float fM30constructorimpl = DeviceParameterResult.Success.FloatValue.m30constructorimpl(getSDKAppID().density);
        if (i2 == 0) {
            int i3 = 73 / 0;
        }
        getSDKReferenceNumber = (getSDKTransactionID + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return fM30constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKTransactionID + 73;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        float sDKTransactionID = getSDKTransactionID();
        if (i2 == 0) {
            return DeviceParameterResult.Success.FloatValue.m29boximpl(sDKTransactionID);
        }
        DeviceParameterResult.Success.FloatValue.m29boximpl(sDKTransactionID);
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
