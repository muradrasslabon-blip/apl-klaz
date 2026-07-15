package atd.z;

import android.app.Application;
import android.widget.ExpandableListView;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultTimeout extends getErrorCode {
    private static char[] AuthenticationRequestParameters = null;
    private static int ChallengeResult = 0;
    private static boolean getDeviceData = false;
    private static int getMessageVersion = 1;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static int getSDKReferenceNumber;
    private static boolean getSDKTransactionID;

    static {
        getSDKTransactionID();
        ExpandableListView.getPackedPositionForChild(0, 0);
        new getSDKReferenceNumber((byte) 0);
        getSDKEphemeralPublicKey = (ChallengeResult + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeResultTimeout(Application application) {
        super(application);
        application.getClass();
    }

    public static void getSDKTransactionID() {
        AuthenticationRequestParameters = new char[]{21724, 21676, 21712, 21718};
        getSDKReferenceNumber = 1286296735;
        getDeviceData = true;
        getSDKTransactionID = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[PHI: r3
      0x002b: PHI (r3v3 android.net.wifi.WifiManager) = (r3v2 android.net.wifi.WifiManager), (r3v15 android.net.wifi.WifiManager) binds: [B:10:0x0029, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r3 = this;
            int r0 = atd.z.ChallengeResultTimeout.getMessageVersion
            int r0 = r0 + 95
            int r0 = r0 % 128
            atd.z.ChallengeResultTimeout.getSDKAppID = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L85
            int r0 = atd.z.ChallengeResultTimeout.getSDKAppID
            int r0 = r0 + 89
            int r1 = r0 % 128
            atd.z.ChallengeResultTimeout.getMessageVersion = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L25
            android.net.wifi.WifiManager r3 = r3.ChallengeResult()
            r0 = 25
            int r0 = r0 / 0
            if (r3 == 0) goto L7d
            goto L2b
        L25:
            android.net.wifi.WifiManager r3 = r3.ChallengeResult()
            if (r3 == 0) goto L7d
        L2b:
            int r3 = r3.getMaxNumberOfChannelsPerNetworkSpecifierRequest()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r0 = r3.intValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r0 = r0.length()
            r1 = 11
            r2 = 0
            if (r0 > r1) goto L5d
            int r0 = atd.z.ChallengeResultTimeout.getSDKAppID
            int r0 = r0 + 13
            int r1 = r0 % 128
            atd.z.ChallengeResultTimeout.getMessageVersion = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L51
            goto L5d
        L51:
            int r1 = r1 + 113
            int r0 = r1 % 128
            atd.z.ChallengeResultTimeout.getSDKAppID = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L5c
            goto L66
        L5c:
            throw r2
        L5d:
            int r3 = atd.z.ChallengeResultTimeout.getSDKAppID
            int r3 = r3 + 119
            int r3 = r3 % 128
            atd.z.ChallengeResultTimeout.getMessageVersion = r3
            r3 = r2
        L66:
            if (r3 == 0) goto L7d
            int r0 = atd.z.ChallengeResultTimeout.getMessageVersion
            int r0 = r0 + 43
            int r0 = r0 % 128
            atd.z.ChallengeResultTimeout.getSDKAppID = r0
            int r3 = r3.intValue()
            int r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m37constructorimpl(r3)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$IntValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m36boximpl(r3)
            return r3
        L7d:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        L85:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED
            r3.<init>(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.ChallengeResultTimeout.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        private getSDKReferenceNumber() {
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }
}
