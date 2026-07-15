package atd.o;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Build;
import android.text.TextUtils;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends getSDKReferenceNumber {
    private static int[] AuthenticationRequestParameters = null;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        TextUtils.getOffsetBefore("", 0);
        new AuthenticationRequestParameters((byte) 0);
        getDeviceData = (getSDKReferenceNumber + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private getSDKTransactionID(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    private static String AuthenticationRequestParameters(BluetoothDevice bluetoothDevice) {
        getSDKAppID = (getSDKTransactionID + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String alias = bluetoothDevice.getAlias();
        getSDKAppID = (getSDKTransactionID + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return alias;
    }

    public static void getSDKTransactionID() {
        AuthenticationRequestParameters = new int[]{-1333315867, 798175738, 1296536455, 595562711, 772451829, -308532885, 38309559, -169894078, -260259670, 88305010, 1658857444, -1760862374, -35386676, -389688144, -336273450, 764989193, 1370936896, 360762333};
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        Set<BluetoothDevice> sDKTransactionID;
        if (Build.VERSION.SDK_INT < 30) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
            getSDKAppID = (getSDKTransactionID + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure;
        }
        if (!getMessageVersion()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        ArrayList arrayList = new ArrayList();
        BluetoothAdapter sDKEphemeralPublicKey = getSDKEphemeralPublicKey();
        if (sDKEphemeralPublicKey != null && (sDKTransactionID = getSDKTransactionID(sDKEphemeralPublicKey)) != null) {
            for (BluetoothDevice bluetoothDevice : sDKTransactionID) {
                if (bluetoothDevice != null) {
                    getSDKTransactionID = (getSDKAppID + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    String strAuthenticationRequestParameters = AuthenticationRequestParameters(bluetoothDevice);
                    if (strAuthenticationRequestParameters != null) {
                        arrayList.add(strAuthenticationRequestParameters);
                        getSDKTransactionID = (getSDKAppID + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    }
                }
            }
        }
        return DeviceParameterResult.Success.StringsListValue.m57boximpl(DeviceParameterResult.Success.StringsListValue.m58constructorimpl(arrayList));
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKTransactionID(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }

    private static Set<BluetoothDevice> getSDKTransactionID(BluetoothAdapter bluetoothAdapter) {
        int i = getSDKTransactionID + 67;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            bluetoothAdapter.getBondedDevices();
            throw null;
        }
        Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
        int i2 = getSDKAppID + 59;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return bondedDevices;
        }
        throw null;
    }
}
