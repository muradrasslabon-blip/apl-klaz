package atd.n;

import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class protocolError extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int getDeviceData = 0;
    private static int getMessageVersion = 0;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static byte[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        TextUtils.indexOf("", "");
        TextUtils.getCapsMode("", 0, 0);
        Color.red(0);
        TextUtils.getOffsetAfter("", 0);
        Color.alpha(0);
        new getSDKTransactionID((byte) 0);
        int i = getSDKEphemeralPublicKey + 3;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 15 / 0;
        }
    }

    public static void AuthenticationRequestParameters() {
        AuthenticationRequestParameters = 222655293;
        getSDKAppID = 829166713;
        getSDKTransactionID = 1906128311;
        getSDKReferenceNumber = new byte[]{-123, -124, -78, 35};
    }

    private static String getSDKTransactionID() {
        int i = BuildConfig + 79;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            String str = Build.USER;
            str.getClass();
            return DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        }
        String str2 = Build.USER;
        str2.getClass();
        int i2 = 56 / 0;
        return DeviceParameterResult.Success.StringValue.m51constructorimpl(str2);
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        BuildConfig = (getDeviceData + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(getSDKTransactionID());
        int i = getDeviceData + 51;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 34 / 0;
        }
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        private getSDKTransactionID() {
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }
}
