package atd.l;

import android.os.Build;
import android.os.SystemClock;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static char[] AuthenticationRequestParameters = null;
    private static int ChallengeResult = 1;
    private static char getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    static {
        getSDKAppID();
        SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtimeNanos();
        new C0010getDeviceData((byte) 0);
        int i = getSDKTransactionID + 69;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 62 / 0;
        }
    }

    private static String AuthenticationRequestParameters() {
        getSDKAppID = (getSDKReferenceNumber + 123) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String str = Build.VERSION.INCREMENTAL;
        str.getClass();
        String strM51constructorimpl = DeviceParameterResult.Success.StringValue.m51constructorimpl(str);
        int i = getSDKAppID + 53;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return strM51constructorimpl;
        }
        throw null;
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = new char[]{30967, 30855, 30966, 30960};
        getDeviceData = (char) 19806;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getSDKReferenceNumber = (getSDKAppID + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(AuthenticationRequestParameters());
        getSDKAppID = (getSDKReferenceNumber + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: renamed from: atd.l.getDeviceData$getDeviceData, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0010getDeviceData {
        private C0010getDeviceData() {
        }

        public /* synthetic */ C0010getDeviceData(byte b) {
            this();
        }
    }
}
