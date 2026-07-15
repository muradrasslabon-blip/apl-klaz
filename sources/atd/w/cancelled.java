package atd.w;

import android.app.Application;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.KeyEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class cancelled extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        getSDKTransactionID();
        SystemClock.elapsedRealtime();
        KeyEvent.normalizeMetaState(0);
        Color.red(0);
        new getSDKAppID((byte) 0);
        AuthenticationRequestParameters = (getSDKTransactionID + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cancelled(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    public static void getSDKTransactionID() {
        getSDKReferenceNumber = 711855285;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[PHI: r3
      0x0024: PHI (r3v14 android.telephony.TelephonyManager) = (r3v13 android.telephony.TelephonyManager), (r3v17 android.telephony.TelephonyManager) binds: [B:10:0x0022, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            if (r0 < r1) goto L2f
            int r0 = atd.w.cancelled.getDeviceData
            int r0 = r0 + 87
            int r1 = r0 % 128
            atd.w.cancelled.getSDKAppID = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L1e
            android.telephony.TelephonyManager r3 = r3.ChallengeResult()
            r0 = 55
            int r0 = r0 / 0
            if (r3 == 0) goto L2d
            goto L24
        L1e:
            android.telephony.TelephonyManager r3 = r3.ChallengeResult()
            if (r3 == 0) goto L2d
        L24:
            int r3 = r3.getActiveModemCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L3d
        L2d:
            r3 = r2
            goto L3d
        L2f:
            android.telephony.TelephonyManager r3 = r3.ChallengeResult()
            if (r3 == 0) goto L2d
            int r3 = r3.getPhoneCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L3d:
            if (r3 == 0) goto L6d
            int r0 = r3.intValue()
            if (r0 < 0) goto L56
            r1 = 6
            if (r0 >= r1) goto L56
            int r0 = atd.w.cancelled.getSDKAppID
            int r0 = r0 + 15
            int r1 = r0 % 128
            atd.w.cancelled.getDeviceData = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L55
            goto L56
        L55:
            r2 = r3
        L56:
            if (r2 == 0) goto L6d
            int r3 = atd.w.cancelled.getSDKAppID
            int r3 = r3 + 71
            int r3 = r3 % 128
            atd.w.cancelled.getDeviceData = r3
            int r3 = r2.intValue()
            int r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m37constructorimpl(r3)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$IntValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m36boximpl(r3)
            return r3
        L6d:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.cancelled.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }

    public /* synthetic */ cancelled(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
