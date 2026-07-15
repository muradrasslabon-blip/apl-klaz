package atd.l;

import android.os.Build;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private static int[] getSDKTransactionID;

    static {
        getSDKAppID();
        TextUtils.indexOf((CharSequence) "", '0');
        new getDeviceData((byte) 0);
        getDeviceData = (getSDKReferenceNumber + 29) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void getSDKAppID() {
        getSDKTransactionID = new int[]{1866077315, -78893750, -1286643136, 959715082, 735766247, 1870779903, -718212420, -1094103413, 172837761, 38002239, -1112082518, -602871040, -334445752, -944424571, -942876575, -2099549016, 420480754, 755296992};
    }

    private static int getSDKTransactionID() {
        int i = getSDKAppID + 23;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return DeviceParameterResult.Success.IntValue.m37constructorimpl(Build.VERSION.SDK_INT);
        }
        DeviceParameterResult.Success.IntValue.m37constructorimpl(Build.VERSION.SDK_INT);
        throw null;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getSDKAppID = (AuthenticationRequestParameters + 69) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.IntValue intValueM36boximpl = DeviceParameterResult.Success.IntValue.m36boximpl(getSDKTransactionID());
        getSDKAppID = (AuthenticationRequestParameters + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return intValueM36boximpl;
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
