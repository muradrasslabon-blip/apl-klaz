package atd.q;

import android.app.Application;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static char AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static int getMessageVersion = 0;
    private static int getSDKAppID = 1;
    private static int getSDKEphemeralPublicKey = 1;
    private static char[] getSDKReferenceNumber;
    private final Application getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        ViewConfiguration.getLongPressTimeout();
        Process.getGidForName("");
        new getDeviceData((byte) 0);
        getMessageVersion = (getSDKEphemeralPublicKey + 105) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public getSDKAppID(Application application) {
        application.getClass();
        this.getSDKTransactionID = application;
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = new char[]{30967, 30974, 30960, 30855};
        AuthenticationRequestParameters = (char) 19806;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKAppID + 105;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0 ? Build.VERSION.SDK_INT < 35 : Build.VERSION.SDK_INT < 77) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        PackageManager packageManager = this.getSDKTransactionID.getPackageManager();
        if (packageManager == null) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        DeviceParameterResult.Success.BooleanValue booleanValueM15boximpl = DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(packageManager.isAppArchivable(this.getSDKTransactionID.getPackageName())));
        getSDKAppID = (getDeviceData + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return booleanValueM15boximpl;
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
