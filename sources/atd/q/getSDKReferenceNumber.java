package atd.q;

import android.app.Application;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 1;
    private static int ChallengeResult = 1;
    private static int getDeviceData;
    private static int[] getSDKAppID;
    private static int getSDKReferenceNumber;
    private final Application getSDKTransactionID;

    static {
        getSDKAppID();
        TextUtils.indexOf("", "");
        new C0013getSDKReferenceNumber((byte) 0);
        getDeviceData = (ChallengeResult + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public getSDKReferenceNumber(Application application) {
        application.getClass();
        this.getSDKTransactionID = application;
    }

    public static void getSDKAppID() {
        getSDKAppID = new int[]{419085078, -755556765, -772413790, -841887130, -674051585, -1416182449, -42025981, 630323585, -123481272, -266067407, -241506858, -194778779, -2041422015, -1805412223, -1909098689, 136282079, 453546170, -254514309};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKReferenceNumber + 21;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        Application application = this.getSDKTransactionID;
        if (i2 == 0) {
            application.getPackageManager().getSystemSharedLibraryNames();
            throw null;
        }
        String[] systemSharedLibraryNames = application.getPackageManager().getSystemSharedLibraryNames();
        if (systemSharedLibraryNames != null) {
            return DeviceParameterResult.Success.IntValue.m36boximpl(DeviceParameterResult.Success.IntValue.m37constructorimpl(systemSharedLibraryNames.length));
        }
        DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        getSDKReferenceNumber = (AuthenticationRequestParameters + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return failure;
    }

    /* JADX INFO: renamed from: atd.q.getSDKReferenceNumber$getSDKReferenceNumber, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0013getSDKReferenceNumber {
        private C0013getSDKReferenceNumber() {
        }

        public /* synthetic */ C0013getSDKReferenceNumber(byte b) {
            this();
        }
    }
}
