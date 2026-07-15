package atd.w;

import android.app.Application;
import android.graphics.ImageFormat;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class protocolError extends InitializeResultSuccess {
    private static int AuthenticationRequestParameters = 0;
    private static int ChallengeResult = 1;
    private static char[] getDeviceData = null;
    private static long getSDKAppID = 0;
    private static int getSDKReferenceNumber = 0;
    private static int getSDKTransactionID = 1;

    static {
        AuthenticationRequestParameters();
        TextUtils.getTrimmedLength("");
        ImageFormat.getBitsPerPixel(0);
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        new getSDKAppID((byte) 0);
        ChallengeResult = (getSDKReferenceNumber + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public protocolError(Application application) {
        super(application);
        application.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getDeviceData = new char[]{62543, 13342, 29823, 46164};
        getSDKAppID = 6333264581057983535L;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r3 = this;
            int r0 = atd.w.protocolError.AuthenticationRequestParameters
            int r0 = r0 + 119
            int r0 = r0 % 128
            atd.w.protocolError.getSDKTransactionID = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 0
            if (r0 >= r1) goto L24
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED
            r3.<init>(r0)
            int r0 = atd.w.protocolError.AuthenticationRequestParameters
            int r0 = r0 + 115
            int r1 = r0 % 128
            atd.w.protocolError.getSDKTransactionID = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L23
            return r3
        L23:
            throw r2
        L24:
            android.telephony.TelephonyManager r3 = r3.ChallengeResult()
            if (r3 == 0) goto L62
            int r0 = atd.w.protocolError.AuthenticationRequestParameters
            int r0 = r0 + 79
            int r1 = r0 % 128
            atd.w.protocolError.getSDKTransactionID = r1
            int r0 = r0 % 2
            java.lang.CharSequence r3 = r3.getSimCarrierIdName()
            if (r0 != 0) goto L41
            r0 = 16
            int r0 = r0 / 0
            if (r3 == 0) goto L62
            goto L43
        L41:
            if (r3 == 0) goto L62
        L43:
            int r0 = atd.w.protocolError.getSDKTransactionID
            int r0 = r0 + 5
            int r1 = r0 % 128
            atd.w.protocolError.AuthenticationRequestParameters = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L5e
            java.lang.String r3 = r3.toString()
            if (r3 == 0) goto L62
            java.lang.String r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r3)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3)
            return r3
        L5e:
            r3.toString()
            throw r2
        L62:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.protocolError.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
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
