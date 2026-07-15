package atd.o;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID extends atd.o.getSDKReferenceNumber {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResult = 0;
    private static char getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static int getSDKReferenceNumber = 1;
    private static long getSDKTransactionID;

    static {
        getSDKTransactionID();
        TextUtils.getOffsetAfter("", 0);
        TextUtils.lastIndexOf("", '0', 0, 0);
        new getSDKReferenceNumber((byte) 0);
        ChallengeResult = (getSDKEphemeralPublicKey + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private getSDKAppID(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    private static Set<BluetoothDevice> AuthenticationRequestParameters(BluetoothAdapter bluetoothAdapter) {
        AuthenticationRequestParameters = (getSDKReferenceNumber + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
        getSDKReferenceNumber = (AuthenticationRequestParameters + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return bondedDevices;
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = 1905653906042338631L;
        getSDKAppID = 1121361888;
        getDeviceData = (char) 15687;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        return new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r0 = new java.util.ArrayList();
        r3 = getSDKEphemeralPublicKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r3 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        r3 = AuthenticationRequestParameters(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r3 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        r3 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r3.hasNext() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        r1 = (android.bluetooth.BluetoothDevice) r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r1 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        r1 = r1.getAddress();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r1 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (atd.o.ChallengeResultCancelled.AuthenticationRequestParameters(r1) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        r0.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        atd.o.getSDKAppID.getSDKReferenceNumber = (atd.o.getSDKAppID.AuthenticationRequestParameters + com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        atd.o.getSDKAppID.AuthenticationRequestParameters = (atd.o.getSDKAppID.getSDKReferenceNumber + 35) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        return com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringsListValue.m57boximpl(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringsListValue.m58constructorimpl(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (getMessageVersion() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        if (getMessageVersion() == false) goto L9;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r3 = this;
            int r0 = atd.o.getSDKAppID.getSDKReferenceNumber
            int r0 = r0 + 47
            int r1 = r0 % 128
            atd.o.getSDKAppID.AuthenticationRequestParameters = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L16
            boolean r0 = r3.getMessageVersion()
            r1 = 1
            int r1 = r1 / 0
            if (r0 != 0) goto L24
            goto L1c
        L16:
            boolean r0 = r3.getMessageVersion()
            if (r0 != 0) goto L24
        L1c:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.MISSING_PERMISSION
            r3.<init>(r0)
            return r3
        L24:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.bluetooth.BluetoothAdapter r3 = r3.getSDKEphemeralPublicKey()
            if (r3 == 0) goto L6a
            java.util.Set r3 = AuthenticationRequestParameters(r3)
            if (r3 == 0) goto L6a
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L3b:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r3.next()
            android.bluetooth.BluetoothDevice r1 = (android.bluetooth.BluetoothDevice) r1
            if (r1 == 0) goto L61
            java.lang.String r1 = r1.getAddress()
            if (r1 == 0) goto L61
            boolean r2 = atd.o.ChallengeResultCancelled.AuthenticationRequestParameters(r1)
            if (r2 == 0) goto L58
            r0.add(r1)
        L58:
            int r1 = atd.o.getSDKAppID.AuthenticationRequestParameters
            int r1 = r1 + 109
            int r1 = r1 % 128
            atd.o.getSDKAppID.getSDKReferenceNumber = r1
            goto L3b
        L61:
            int r1 = atd.o.getSDKAppID.getSDKReferenceNumber
            int r1 = r1 + 35
            int r1 = r1 % 128
            atd.o.getSDKAppID.AuthenticationRequestParameters = r1
            goto L3b
        L6a:
            java.util.List r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringsListValue.m58constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringsListValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringsListValue.m57boximpl(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.o.getSDKAppID.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        private getSDKReferenceNumber() {
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKAppID(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
