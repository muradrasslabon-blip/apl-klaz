package atd.k;

import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getMessageVersion extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static long AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int getDeviceData = 1;
    private static char[] getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private final atd.k.getSDKReferenceNumber getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        TextUtils.indexOf((CharSequence) "", '0', 0);
        Process.myPid();
        TextUtils.lastIndexOf("", '0', 0, 0);
        new getSDKReferenceNumber((byte) 0);
        int i = getSDKEphemeralPublicKey + 27;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 40 / 0;
        }
    }

    private getMessageVersion(Application application, atd.k.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getSDKTransactionID = getsdkreferencenumber;
    }

    public static void AuthenticationRequestParameters() {
        getSDKAppID = new char[]{62541, 47076, 29578, 16309};
        AuthenticationRequestParameters = 8451260710526695380L;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() {
        /*
            r3 = this;
            int r0 = atd.k.getMessageVersion.getDeviceData
            int r0 = r0 + 3
            int r0 = r0 % 128
            atd.k.getMessageVersion.getSDKReferenceNumber = r0
            atd.k.getSDKReferenceNumber r3 = r3.getSDKTransactionID
            java.util.Locale r3 = r3.getDeviceData()
            java.lang.String r0 = r3.getLanguage()
            java.lang.String r3 = r3.getCountry()
            r0.getClass()
            int r1 = r0.length()
            if (r1 != 0) goto L2b
            int r1 = atd.k.getMessageVersion.getDeviceData
            int r1 = r1 + 83
            int r2 = r1 % 128
            atd.k.getMessageVersion.getSDKReferenceNumber = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L3c
        L2b:
            r3.getClass()
            int r1 = r3.length()
            if (r1 != 0) goto L44
            int r3 = atd.k.getMessageVersion.getDeviceData
            int r3 = r3 + 113
            int r3 = r3 % 128
            atd.k.getMessageVersion.getSDKReferenceNumber = r3
        L3c:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r3 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r3.<init>(r0)
            return r3
        L44:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r0 = 45
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r3)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r3 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getMessageVersion.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        private getSDKReferenceNumber() {
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }

    public /* synthetic */ getMessageVersion(Application application) {
        this(application, new AuthenticationRequestParameters(application));
    }
}
