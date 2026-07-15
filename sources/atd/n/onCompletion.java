package atd.n;

import android.os.Build;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class onCompletion extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static long getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        TextUtils.indexOf("", "");
        new getDeviceData((byte) 0);
        AuthenticationRequestParameters = (getDeviceData + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private static String getSDKAppID() {
        int i = getSDKTransactionID + 121;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            String str = Build.TAGS;
            str.getClass();
            return DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        }
        String str2 = Build.TAGS;
        str2.getClass();
        DeviceParameterResult.Success.StringValue.m51constructorimpl(str2);
        throw null;
    }

    public static void getSDKTransactionID() {
        getSDKAppID = -7852082905696785142L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getSDKTransactionID = (getSDKReferenceNumber + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
        getSDKReferenceNumber = (getSDKTransactionID + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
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
}
