package atd.l;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    static {
        getSDKAppID();
        TextUtils.indexOf((CharSequence) "", '0', 0);
        KeyEvent.getMaxKeyCode();
        ViewConfiguration.getKeyRepeatTimeout();
        new getDeviceData((byte) 0);
        getSDKReferenceNumber = (getSDKAppID + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = 711855298;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getDeviceData + 87;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0 && Build.VERSION.SDK_INT < 65) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        DeviceParameterResult.Success.IntValue intValueM36boximpl = DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(Build.VERSION.PREVIEW_SDK_INT));
        int i2 = getSDKTransactionID + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return intValueM36boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int getSDKReferenceNumber;
        public static int getSDKTransactionID;

        private getDeviceData() {
        }

        public static int AuthenticationRequestParameters() {
            int i = getSDKTransactionID;
            int i2 = i % 6178263;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int iMyTid = Process.myTid();
            getSDKReferenceNumber = iMyTid;
            return iMyTid;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
