package atd.as;

import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.Warning;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKEphemeralPublicKey implements Warning {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static short[] ChallengeResult;
    private static int ChallengeResultCancelled;
    public static final getSDKEphemeralPublicKey getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static byte[] getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r6 = r6 * 4
            int r6 = r6 + 101
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r8 = r8 * 4
            int r0 = 1 - r8
            byte[] r1 = atd.as.getSDKEphemeralPublicKey.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L1a
            r6 = r8
            r3 = r1
            r4 = r2
            r1 = r7
            goto L31
        L1a:
            r3 = r2
        L1b:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L31:
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getSDKEphemeralPublicKey.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResultCancelled = 0;
        getMessageVersion = 1;
        BuildConfig = 0;
        getSDKEphemeralPublicKey = 1;
        getSDKAppID();
        getDeviceData = new getSDKEphemeralPublicKey();
        int i = getMessageVersion + 67;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private getSDKEphemeralPublicKey() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r28, int r29, int r30, byte r31, short r32, java.lang.Object[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getSDKEphemeralPublicKey.a(int, int, int, byte, short, java.lang.Object[]):void");
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = -1771538856;
        getSDKAppID = 829166642;
        getSDKReferenceNumber = 1348729044;
        getSDKTransactionID = new byte[]{-48, 6, -35, 0, 57, 76, 121, 117, -117, 115, -123, -118, 107, -46, 52, -113, -122, -123, -60, 43, -108, 127, -50, 83, -127, 119, -75, 61, 123, 114, -46, 60, 113, -55, 33, -125, -115, 113, -115, -124, 119, -128, -125, -49, 61, 123, -110};
    }

    public static void init$0() {
        $$a = new byte[]{52, -114, -70, 47};
        $$b = 28;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        getSDKEphemeralPublicKey = (BuildConfig + 97) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a((-1628433572) - View.combineMeasuredStates(0, 0), TextUtils.indexOf("", "", 0) - 18, 1492884869 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (byte) (38 - MotionEvent.axisFromString("")), (short) TextUtils.indexOf("", ""), objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i = BuildConfig + 55;
        getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        getSDKEphemeralPublicKey = (BuildConfig + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a((-1628433570) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (-19) - TextUtils.lastIndexOf("", '0', 0), 40377 - AndroidCharacter.getMirror('0'), (byte) (TextUtils.lastIndexOf("", '0') - 90), (short) ((-1) - ExpandableListView.getPackedPositionChild(0L)), objArr);
        String strIntern = ((String) objArr[0]).intern();
        getSDKEphemeralPublicKey = (BuildConfig + 113) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        int i = getSDKEphemeralPublicKey + 77;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return Warning.Severity.HIGH;
        }
        Warning.Severity severity = Warning.Severity.LOW;
        throw null;
    }
}
