package atd.o;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class BuildConfig extends getSDKReferenceNumber {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResultCancelled = 1;
    private static char[] getDeviceData = null;
    private static long getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        View.combineMeasuredStates(0, 0);
        SystemClock.currentThreadTimeMillis();
        Process.getElapsedCpuTime();
        new getSDKAppID((byte) 0);
        int i = getSDKTransactionID + 33;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildConfig(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKTransactionID() {
        getDeviceData = new char[]{63455, 12703, 31688, 42300};
        getSDKAppID = 8689815512492094015L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        BluetoothAdapter sDKEphemeralPublicKey = getSDKEphemeralPublicKey();
        if (sDKEphemeralPublicKey == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        getSDKReferenceNumber = (AuthenticationRequestParameters + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.BooleanValue booleanValueM15boximpl = DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(sDKEphemeralPublicKey.isEnabled()));
        int i = AuthenticationRequestParameters + 25;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return booleanValueM15boximpl;
        }
        throw null;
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
