package atd.n;

import android.os.Build;
import android.view.View;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultKt extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static long getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        getSDKAppID();
        View.MeasureSpec.getSize(0);
        new getDeviceData((byte) 0);
        AuthenticationRequestParameters = (getSDKAppID + 77) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void getSDKAppID() {
        getSDKReferenceNumber = 2400164818168300198L;
    }

    private static String getSDKTransactionID() {
        getSDKTransactionID = (getDeviceData + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String str = Build.TYPE;
        str.getClass();
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        getDeviceData = (getSDKTransactionID + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strM51constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getDeviceData = (getSDKTransactionID + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(getSDKTransactionID());
        int i = getSDKTransactionID + 113;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return stringValueM50boximpl;
        }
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
