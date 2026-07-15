package atd.k;

import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class protocolError extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static boolean AuthenticationRequestParameters = false;
    private static int BuildConfig = 0;
    private static int ChallengeResult = 1;
    private static int ChallengeResultCancelled = 1;
    private static int getDeviceData;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char[] getSDKReferenceNumber;
    private final cancelled getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        TextUtils.getOffsetAfter("", 0);
        new AuthenticationRequestParameters((byte) 0);
        ChallengeResultCancelled = (BuildConfig + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public /* synthetic */ protocolError(byte b) {
        this(new getDeviceData());
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = new char[]{21665, 21682, 21684};
        getDeviceData = 1286296674;
        getSDKAppID = true;
        AuthenticationRequestParameters = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r4 = this;
            atd.k.cancelled r4 = r4.getSDKTransactionID
            long r0 = r4.getSDKAppID()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            long r0 = r4.longValue()
            r2 = -720(0xfffffffffffffd30, double:NaN)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L23
            int r2 = atd.k.protocolError.ChallengeResult
            int r2 = r2 + 49
            int r2 = r2 % 128
            atd.k.protocolError.getSDKEphemeralPublicKey = r2
            r2 = 841(0x349, double:4.155E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2b
            goto L34
        L23:
            int r4 = atd.k.protocolError.ChallengeResult
            int r4 = r4 + 95
            int r4 = r4 % 128
            atd.k.protocolError.getSDKEphemeralPublicKey = r4
        L2b:
            int r4 = atd.k.protocolError.getSDKEphemeralPublicKey
            int r4 = r4 + 11
            int r4 = r4 % 128
            atd.k.protocolError.ChallengeResult = r4
            r4 = 0
        L34:
            if (r4 == 0) goto L43
            long r0 = r4.longValue()
            long r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.LongValue.m44constructorimpl(r0)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$LongValue r4 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.LongValue.m43boximpl(r0)
            return r4
        L43:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r4 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r4.<init>(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.protocolError.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    private protocolError(cancelled cancelledVar) {
        cancelledVar.getClass();
        this.getSDKTransactionID = cancelledVar;
    }

    public protocolError() {
        this((byte) 0);
    }
}
