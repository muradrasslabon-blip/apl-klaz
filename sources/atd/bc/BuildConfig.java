package atd.bc;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class BuildConfig {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResult;
    private static long getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    public static final BuildConfig getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r7, byte r8, short r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 + 4
            int r9 = 106 - r9
            byte[] r0 = atd.bc.BuildConfig.$$a
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r0
            r5 = r2
            r0 = r7
            goto L2c
        L13:
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r2
        L17:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            int r9 = r9 + 1
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L2c:
            int r9 = -r9
            int r7 = r7 + r9
            r9 = r0
            r0 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.BuildConfig.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getMessageVersion = 0;
        ChallengeResult = 1;
        AuthenticationRequestParameters = 0;
        getSDKAppID = 1;
        getDeviceData();
        MotionEvent.axisFromString("");
        ViewConfiguration.getScrollDefaultDelay();
        TextUtils.lastIndexOf("", '0', 0, 0);
        getSDKReferenceNumber = new BuildConfig();
        int i = ChallengeResult + 57;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private BuildConfig() {
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r32, char r33, int r34, java.lang.Object[] r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.BuildConfig.a(int, char, int, java.lang.Object[]):void");
    }

    private static void getDeviceData(int i, String str, String str2) throws Throwable {
        int i2;
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        a(View.combineMeasuredStates(0, 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 6, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(str);
        String string = sb.toString();
        while (str2.length() > 3950) {
            Log.println(i, string, str2.substring(0, 3950));
            String strSubstring = str2.substring(3950);
            int length = strSubstring.length() - 1;
            int i3 = 0;
            boolean z = false;
            while (i3 <= length) {
                if (z) {
                    i2 = length;
                } else {
                    getSDKAppID = (AuthenticationRequestParameters + 7) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    i2 = i3;
                }
                boolean z2 = n.e(strSubstring.charAt(i2), 32) <= 0;
                if (z) {
                    if (z2) {
                        AuthenticationRequestParameters = (getSDKAppID + 37) % UserVerificationMethods.USER_VERIFY_PATTERN;
                        length--;
                    }
                } else if (z2) {
                    i3++;
                } else {
                    z = true;
                }
            }
            str2 = strSubstring.subSequence(i3, length + 1).toString();
            AuthenticationRequestParameters = (getSDKAppID + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        Log.println(i, string, str2);
    }

    public static void init$0() {
        $$a = new byte[]{88, -124, -103, 69};
        $$b = 112;
    }

    public final void getSDKAppID(String str, String str2) {
        AuthenticationRequestParameters = (getSDKAppID + 123) % UserVerificationMethods.USER_VERIFY_PATTERN;
        str.getClass();
        str2.getClass();
        getDeviceData(6, str, str2);
        AuthenticationRequestParameters = (getSDKAppID + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public final void getSDKTransactionID(String str, String str2) {
        getSDKAppID = (AuthenticationRequestParameters + 3) % UserVerificationMethods.USER_VERIFY_PATTERN;
        str.getClass();
        str2.getClass();
        getDeviceData(5, str, str2);
        int i = getSDKAppID + 71;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 79 / 0;
        }
    }

    public static void getDeviceData() {
        getSDKTransactionID = new char[]{62575, 887, 6910, 4515, 10516, 8274};
        getDeviceData = 6782945218634711876L;
    }
}
