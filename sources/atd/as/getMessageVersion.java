package atd.as;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.adyen.threeds2.Warning;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getMessageVersion implements getSDKTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] AuthenticationRequestParameters;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    public static final getMessageVersion getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static long getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, short r6, short r7) {
        /*
            int r7 = 106 - r7
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r5 = r5 * 4
            int r5 = 4 - r5
            byte[] r1 = atd.as.getMessageVersion.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            r3 = r1[r5]
        L26:
            int r7 = r7 + r3
            int r5 = r5 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getMessageVersion.$$c(int, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResultCancelled = 0;
        ChallengeResult = 1;
        getSDKReferenceNumber = 0;
        getSDKAppID = 1;
        getDeviceData();
        getDeviceData = new getMessageVersion();
        ChallengeResultCancelled = (ChallengeResult + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getMessageVersion() {
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r27, char r28, int r29, java.lang.Object[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getMessageVersion.a(int, char, int, java.lang.Object[]):void");
    }

    public static void getDeviceData() {
        AuthenticationRequestParameters = new char[]{47251, 46845, 42029, 37831, 26049, 27543, 31012, 20107, 23641, 11746, 13215, 282, 5798, 58442, 62865, 64370, 51486, 57047, 44087, 48588, 33601, 37055, 26258, 29742, 17854, 19282, 22779, 11894, 15361, 3567, 4902, 57554, 63097, 51199, 54745, 56083, 43164, 48753, 36781, 40395, 25357, 28838, 18010, 22464, 9586, 11008, 14467, 3647, 8077, 60760, 62187, 49347, 54789, 42942, 46421, 47871, 34936, 40469, 28583, 32125};
        getSDKTransactionID = -1537214975415747996L;
    }

    public static void init$0() {
        $$a = new byte[]{47, -7, -1, 23};
        $$b = 122;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        Object obj;
        int i = getSDKAppID + 53;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            a(ViewConfiguration.getKeyRepeatTimeout() >> 90, (char) ((SystemClock.elapsedRealtime() > 1L ? 1 : (SystemClock.elapsedRealtime() == 1L ? 0 : -1)) + 7161), 3 >> (ViewConfiguration.getScrollFriction() > 1.0f ? 1 : (ViewConfiguration.getScrollFriction() == 1.0f ? 0 : -1)), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(ViewConfiguration.getKeyRepeatTimeout() >> 16, (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 19661), 5 - (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        getSDKReferenceNumber = (getSDKAppID + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        getSDKReferenceNumber = (getSDKAppID + 35) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(Color.alpha(0) + 4, (char) (TextUtils.lastIndexOf("", '0') + 37276), 55 - TextUtils.lastIndexOf("", '0'), objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i = getSDKReferenceNumber + 3;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 73 / 0;
        }
        return strIntern;
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        int i = getSDKReferenceNumber + 47;
        getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return Warning.Severity.MEDIUM;
        }
        Warning.Severity severity = Warning.Severity.LOW;
        throw null;
    }
}
