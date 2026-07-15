package atd.n;

import android.os.Build;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.room.coroutines.f;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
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
        AuthenticationRequestParameters();
        Gravity.getAbsoluteGravity(0, 0);
        ViewConfiguration.getMaximumDrawingCacheSize();
        KeyEvent.getDeadChar(0, 0);
        new getSDKTransactionID((byte) 0);
        getSDKReferenceNumber = (getSDKTransactionID + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void AuthenticationRequestParameters() {
        AuthenticationRequestParameters = 711855171;
    }

    private static String getSDKAppID() {
        getDeviceData = (getSDKAppID + 29) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String str = Build.DISPLAY;
        str.getClass();
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        getSDKAppID = (getDeviceData + 7) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strM51constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKAppID + 25;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
            throw null;
        }
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
        getSDKAppID = (getDeviceData + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        public static int getSDKAppID;
        public static int getSDKReferenceNumber;

        private getSDKTransactionID() {
        }

        public static int getSDKReferenceNumber() {
            int i = getSDKReferenceNumber;
            int i2 = i % 8999292;
            getSDKReferenceNumber = i + 1;
            if (i2 != 0) {
                return getSDKAppID;
            }
            int iA = f.a();
            getSDKAppID = iA;
            return iA;
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }
}
