package atd.n;

import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResult extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResult = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static long getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        SystemClock.uptimeMillis();
        ViewConfiguration.getLongPressTimeout();
        KeyEvent.getMaxKeyCode();
        new getSDKTransactionID((byte) 0);
        int i = getDeviceData + 21;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static void AuthenticationRequestParameters() {
        getSDKTransactionID = new char[]{35181, 41948, 56472, 2389};
        getSDKReferenceNumber = 5231053627303780046L;
    }

    private static String getSDKAppID() {
        int i = getSDKAppID + 27;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            String str = Build.ID;
            str.getClass();
            return DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        }
        String str2 = Build.ID;
        str2.getClass();
        DeviceParameterResult.Success.StringValue.m51constructorimpl(str2);
        throw null;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        AuthenticationRequestParameters = (getSDKAppID + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(getSDKAppID());
        int i = AuthenticationRequestParameters + 29;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 94 / 0;
        }
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        public static int getSDKAppID;
        public static int getSDKTransactionID;

        private getSDKTransactionID() {
        }

        public static int getSDKAppID() {
            int i = getSDKTransactionID;
            int i2 = i % 6922190;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return getSDKAppID;
            }
            int i3 = (int) Runtime.getRuntime().totalMemory();
            getSDKAppID = i3;
            return i3;
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }
}
