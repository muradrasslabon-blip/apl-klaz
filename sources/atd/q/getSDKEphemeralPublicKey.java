package atd.q;

import android.app.Application;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.room.coroutines.f;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKEphemeralPublicKey extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static char[] AuthenticationRequestParameters = null;
    private static int ChallengeResult = 0;
    private static int getMessageVersion = 1;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static long getSDKTransactionID;
    private final Application getDeviceData;

    static {
        getSDKAppID();
        ViewConfiguration.getJumpTapTimeout();
        ViewConfiguration.getScrollDefaultDelay();
        View.resolveSize(0, 0);
        new getSDKTransactionID((byte) 0);
        int i = getMessageVersion + 5;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 92 / 0;
        }
    }

    public getSDKEphemeralPublicKey(Application application) {
        application.getClass();
        this.getDeviceData = application;
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = new char[]{10866, 42945, 12679, 33614};
        getSDKTransactionID = -1325971788906071603L;
    }

    private boolean getSDKTransactionID() {
        getSDKReferenceNumber = (getSDKAppID + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
        boolean zM16constructorimpl = DeviceParameterResult.Success.BooleanValue.m16constructorimpl(this.getDeviceData.getPackageManager().isSafeMode());
        int i = getSDKAppID + 9;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return zM16constructorimpl;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getSDKReferenceNumber = (getSDKAppID + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.BooleanValue booleanValueM15boximpl = DeviceParameterResult.Success.BooleanValue.m15boximpl(getSDKTransactionID());
        getSDKAppID = (getSDKReferenceNumber + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return booleanValueM15boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID {
        public static int getSDKReferenceNumber;
        public static int getSDKTransactionID;

        private getSDKTransactionID() {
        }

        public static int getSDKAppID() {
            int i = getSDKReferenceNumber;
            int i2 = i % 8556205;
            getSDKReferenceNumber = i + 1;
            if (i2 != 0) {
                return getSDKTransactionID;
            }
            int iA = f.a();
            getSDKTransactionID = iA;
            return iA;
        }

        public /* synthetic */ getSDKTransactionID(byte b) {
            this();
        }
    }
}
