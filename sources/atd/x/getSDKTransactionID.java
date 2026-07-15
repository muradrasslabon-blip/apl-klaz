package atd.x;

import android.app.Application;
import android.view.ViewConfiguration;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static int getMessageVersion;
    private static char getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(short r5, int r6, int r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 4
            int r7 = r7 * 3
            int r7 = r7 + 66
            byte[] r0 = atd.x.getSDKTransactionID.$$a
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r0[r5]
        L26:
            int r4 = -r4
            int r5 = r5 + 1
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKTransactionID.$$d(short, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        BuildConfig = 1;
        getMessageVersion = 0;
        ChallengeResult = 1;
        getSDKTransactionID();
        ViewConfiguration.getDoubleTapTimeout();
        new C0017getSDKTransactionID((byte) 0);
        getSDKEphemeralPublicKey = (BuildConfig + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getSDKTransactionID(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getDeviceData = getsdkreferencenumber;
    }

    private static boolean AuthenticationRequestParameters(String str) throws Throwable {
        Object[] objArr = new Object[1];
        b("빾⾷胦鑣組셠᠄\uf518⬗呜淳⍼", (ViewConfiguration.getFadingEdgeLength() >> 16) + 12, objArr);
        String strIntern = ((String) objArr[0]).intern();
        strIntern.getClass();
        Pattern patternCompile = Pattern.compile(strIntern);
        patternCompile.getClass();
        str.getClass();
        if (patternCompile.matcher(str).matches()) {
            int i = ChallengeResult + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
            getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i2 = i % 2;
            int length = str.length();
            if (i2 == 0 ? length == 16 : length == 26) {
                getMessageVersion = (ChallengeResult + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(java.lang.String r31, int r32, java.lang.Object[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKTransactionID.b(java.lang.String, int, java.lang.Object[]):void");
    }

    public static void getSDKTransactionID() {
        getSDKAppID = (char) 57160;
        getSDKReferenceNumber = (char) 36619;
        getSDKTransactionID = (char) 34722;
        AuthenticationRequestParameters = (char) 30189;
    }

    public static void init$0() {
        $$a = new byte[]{77, -47, 38, 84};
        $$b = 24;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004f A[PHI: r5
      0x004f: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v12 java.lang.String) binds: [B:8:0x004d, B:5:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = atd.x.getSDKTransactionID.ChallengeResult
            int r0 = r0 + 113
            int r1 = r0 % 128
            atd.x.getSDKTransactionID.getMessageVersion = r1
            int r0 = r0 % 2
            atd.t.getSDKReferenceNumber r5 = r5.getDeviceData
            r1 = 1
            java.lang.String r2 = "⏣꽯꿗뤐髏鄗恔\ue0fb欽毘"
            r3 = 0
            if (r0 == 0) goto L32
            int r0 = android.os.Process.getThreadPriority(r3)
            int r0 = r0 + 72
            int r0 = r0 >>> 29
            r4 = 116(0x74, float:1.63E-43)
            int r0 = r4 >> r0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            b(r2, r0, r1)
            r0 = r1[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r5 = r5.AuthenticationRequestParameters(r0)
            if (r5 == 0) goto L72
            goto L4f
        L32:
            int r0 = android.os.Process.getThreadPriority(r3)
            int r0 = r0 + 20
            int r0 = r0 >> 6
            int r0 = 10 - r0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            b(r2, r0, r1)
            r0 = r1[r3]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r5 = r5.AuthenticationRequestParameters(r0)
            if (r5 == 0) goto L72
        L4f:
            boolean r0 = AuthenticationRequestParameters(r5)
            if (r0 == 0) goto L5e
            int r0 = atd.x.getSDKTransactionID.ChallengeResult
            int r0 = r0 + 43
            int r0 = r0 % 128
            atd.x.getSDKTransactionID.getMessageVersion = r0
            goto L67
        L5e:
            int r5 = atd.x.getSDKTransactionID.ChallengeResult
            int r5 = r5 + 71
            int r5 = r5 % 128
            atd.x.getSDKTransactionID.getMessageVersion = r5
            r5 = 0
        L67:
            if (r5 == 0) goto L72
            java.lang.String r5 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r5)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r5 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r5)
            return r5
        L72:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r5 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.x.getSDKTransactionID.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: renamed from: atd.x.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0017getSDKTransactionID {
        private C0017getSDKTransactionID() {
        }

        public /* synthetic */ C0017getSDKTransactionID(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKTransactionID(Application application) {
        this(application, new atd.t.getSDKTransactionID(application));
    }
}
