package atd.l;

import android.os.Build;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private static int[] getSDKAppID = null;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    static {
        getSDKAppID();
        ViewConfiguration.getMinimumFlingVelocity();
        new getSDKAppID((byte) 0);
        int i = getSDKTransactionID + 115;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static void getSDKAppID() {
        getSDKAppID = new int[]{1431513649, 508641815, -23333262, -1181222670, 2127676421, -1279086798, 604276790, -1334834957, -270996766, 1648893730, -763539884, 1115034484, 63563408, 1938254518, -1472772887, -996862127, -619747898, -267448808};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        String str = Build.VERSION.SECURITY_PATCH;
        str.getClass();
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(str));
        getSDKReferenceNumber = (AuthenticationRequestParameters + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }
}
