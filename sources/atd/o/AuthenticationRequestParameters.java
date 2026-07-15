package atd.o;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.os.Process;
import android.view.ViewConfiguration;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends getSDKReferenceNumber {
    private static int AuthenticationRequestParameters = 1;
    private static int ChallengeResult = 1;
    private static int getDeviceData;
    private static long getSDKAppID;
    private static int getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    static {
        getSDKAppID();
        Process.getElapsedCpuTime();
        ViewConfiguration.getZoomControlsTimeout();
        ViewConfiguration.getGlobalActionKeyTimeout();
        new getSDKAppID((byte) 0);
        getDeviceData = (ChallengeResult + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AuthenticationRequestParameters(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    private static String getDeviceData(BluetoothAdapter bluetoothAdapter) {
        getSDKReferenceNumber = (AuthenticationRequestParameters + 41) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String address = bluetoothAdapter.getAddress();
        AuthenticationRequestParameters = (getSDKReferenceNumber + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return address;
    }

    public static void getSDKAppID() {
        getSDKTransactionID = new char[]{36062, 27760, 19730, 11835};
        getSDKAppID = 603573462692861137L;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r3 = this;
            boolean r0 = r3.getMessageVersion()
            r1 = 0
            if (r0 != 0) goto L25
            int r0 = atd.o.AuthenticationRequestParameters.AuthenticationRequestParameters
            int r0 = r0 + 35
            int r2 = r0 % 128
            atd.o.AuthenticationRequestParameters.getSDKReferenceNumber = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L21
            boolean r0 = r3.ChallengeResultCancelled()
            if (r0 != 0) goto L25
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.MISSING_PERMISSION
            r3.<init>(r0)
            return r3
        L21:
            r3.ChallengeResultCancelled()
            throw r1
        L25:
            android.bluetooth.BluetoothAdapter r3 = r3.getSDKEphemeralPublicKey()
            if (r3 == 0) goto L85
            java.lang.String r3 = getDeviceData(r3)
            if (r3 == 0) goto L85
            int r0 = atd.o.AuthenticationRequestParameters.AuthenticationRequestParameters
            int r0 = r0 + 111
            int r2 = r0 % 128
            atd.o.AuthenticationRequestParameters.getSDKReferenceNumber = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L48
            boolean r0 = atd.o.ChallengeResultCancelled.AuthenticationRequestParameters(r3)
            r2 = 82
            int r2 = r2 / 0
            if (r0 == 0) goto L5c
            goto L4e
        L48:
            boolean r0 = atd.o.ChallengeResultCancelled.AuthenticationRequestParameters(r3)
            if (r0 == 0) goto L5c
        L4e:
            int r0 = atd.o.AuthenticationRequestParameters.getSDKReferenceNumber
            int r0 = r0 + 61
            int r2 = r0 % 128
            atd.o.AuthenticationRequestParameters.AuthenticationRequestParameters = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L5b
            goto L65
        L5b:
            throw r1
        L5c:
            int r3 = atd.o.AuthenticationRequestParameters.getSDKReferenceNumber
            int r3 = r3 + 29
            int r3 = r3 % 128
            atd.o.AuthenticationRequestParameters.AuthenticationRequestParameters = r3
            r3 = r1
        L65:
            if (r3 == 0) goto L85
            int r0 = atd.o.AuthenticationRequestParameters.getSDKReferenceNumber
            int r0 = r0 + 69
            int r0 = r0 % 128
            atd.o.AuthenticationRequestParameters.AuthenticationRequestParameters = r0
            java.lang.String r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r3)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3)
            int r0 = atd.o.AuthenticationRequestParameters.getSDKReferenceNumber
            int r0 = r0 + 45
            int r2 = r0 % 128
            atd.o.AuthenticationRequestParameters.AuthenticationRequestParameters = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L84
            return r3
        L84:
            throw r1
        L85:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.o.AuthenticationRequestParameters.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }

    public /* synthetic */ AuthenticationRequestParameters(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
