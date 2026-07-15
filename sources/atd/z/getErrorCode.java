package atd.z;

import android.app.Application;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class getErrorCode extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int BuildConfig;
    private static char ChallengeResultCancelled;
    private static char getDeviceData;
    private static int getMessageVersion;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;
    private final com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters AuthenticationRequestParameters;
    private final Application getSDKAppID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(int r5, int r6, int r7) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = atd.z.getErrorCode.$$a
            int r6 = r6 * 3
            int r6 = r6 + 66
            int r5 = r5 * 2
            int r5 = 3 - r5
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L18
            r4 = r7
            r3 = r2
            goto L2a
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r5 = r5 + 1
            if (r3 != r7) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            int r3 = r3 + 1
            r4 = r1[r5]
        L2a:
            int r4 = -r4
            int r6 = r6 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.getErrorCode.$$d(int, int, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        BuildConfig = 0;
        getMessageVersion = 1;
        getSDKTransactionID = (char) 30635;
        getDeviceData = (char) 61879;
        getSDKReferenceNumber = (char) 40739;
        ChallengeResultCancelled = (char) 17001;
    }

    public getErrorCode(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        application.getClass();
        authenticationRequestParameters.getClass();
        this.getSDKAppID = application;
        this.AuthenticationRequestParameters = authenticationRequestParameters;
    }

    private static void b(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultCompleted challengeResultCompleted = new atd.bb.ChallengeResultCompleted();
        char[] cArr2 = new char[cArr.length];
        challengeResultCompleted.getDeviceData = 0;
        int i2 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i3 = challengeResultCompleted.getDeviceData;
            if (i3 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $11 = ($10 + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr3[0] = cArr[i3];
            int i4 = 1;
            cArr3[1] = cArr[i3 + 1];
            int i5 = 58224;
            int i6 = 0;
            while (i6 < 16) {
                $10 = ($11 + 29) % UserVerificationMethods.USER_VERIFY_PATTERN;
                char c = cArr3[i4];
                char c2 = cArr3[0];
                int i7 = (c2 + i5) ^ ((c2 << 4) + ((char) (((long) getSDKReferenceNumber) ^ 5320350835299930193L)));
                int i8 = c2 >>> 5;
                int i9 = i4;
                int i10 = i2;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(ChallengeResultCancelled);
                    objArr2[i10] = Integer.valueOf(i8);
                    objArr2[i9] = Integer.valueOf(i7);
                    objArr2[0] = Integer.valueOf(c);
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                    Class cls = Integer.TYPE;
                    if (sDKTransactionID == null) {
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2829 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), ExpandableListView.getPackedPositionGroup(0L) + 27, -362226441, false, $$d(0, 0, 0), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    cArr3[i9] = cCharValue;
                    char c3 = cArr3[0];
                    int i11 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) getSDKTransactionID) ^ 5320350835299930193L)));
                    int i12 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(getDeviceData);
                    objArr3[i10] = Integer.valueOf(i12);
                    objArr3[i9] = Integer.valueOf(i11);
                    objArr3[0] = Integer.valueOf(c3);
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2828 - (ViewConfiguration.getTapTimeout() >> 16), (char) ((-1) - MotionEvent.axisFromString("")), View.MeasureSpec.getSize(0) + 27, -362226441, false, $$d(0, 0, 0), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i6++;
                    i4 = i9;
                    i2 = i10;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i13 = i2;
            int i14 = i4;
            int i15 = challengeResultCompleted.getDeviceData;
            cArr2[i15] = cArr3[0];
            cArr2[i15 + 1] = cArr3[i14];
            i2 = i13;
            Object[] objArr4 = new Object[i2];
            objArr4[i14] = challengeResultCompleted;
            objArr4[0] = challengeResultCompleted;
            Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1859796622);
            if (sDKTransactionID3 == null) {
                sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3156, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 25796), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 28, 1296942946, false, $$d(0, i14, 0), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID3).invoke(null, objArr4);
        }
    }

    public static void init$0() {
        $$a = new byte[]{48, -117, 71, 27};
        $$b = 100;
    }

    public final WifiManager ChallengeResult() {
        BuildConfig = (getMessageVersion + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Application application = this.getSDKAppID;
        Object[] objArr = new Object[1];
        b("爽痖弗돠", ExpandableListView.getPackedPositionType(0L) + 4, objArr);
        Object systemService = application.getSystemService(((String) objArr[0]).intern());
        if (!(systemService instanceof WifiManager)) {
            return null;
        }
        WifiManager wifiManager = (WifiManager) systemService;
        BuildConfig = (getMessageVersion + 41) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return wifiManager;
    }

    public final boolean ChallengeResultCancelled() throws Throwable {
        Object obj;
        int i = getMessageVersion + 123;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters = this.AuthenticationRequestParameters;
        if (i2 != 0) {
            Object[] objArr = new Object[1];
            b("樱橠邑緢媻)泥혂\ufb1a䉽싳⇱\uf54c\uf570Ṏ劂\ue05eざ㨲\ue092⥯燧깰\uf03d\uf5fb炩奯膧ƽk핗ꖑ饔猌䧯㟒য়뿫", ViewConfiguration.getScrollBarFadeDuration() + 113, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            b("樱橠邑緢媻)泥혂\ufb1a䉽싳⇱\uf54c\uf570Ṏ劂\ue05eざ㨲\ue092⥯燧깰\uf03d\uf5fb炩奯膧ƽk핗ꖑ饔猌䧯㟒য়뿫", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 38, objArr2);
            obj = objArr2[0];
        }
        return authenticationRequestParameters.getSDKAppID(((String) obj).intern());
    }

    public final boolean getSDKEphemeralPublicKey() throws Throwable {
        getMessageVersion = (BuildConfig + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
        com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters = this.AuthenticationRequestParameters;
        Object[] objArr = new Object[1];
        b("樱橠邑緢媻)泥혂\ufb1a䉽싳⇱\uf54c\uf570Ṏ劂\ue05eざ⢓គ伻\ufdedয়뿫\ue1bf爠奯膧ƽk䟀砾鎛ꋚ柬堬", 36 - ExpandableListView.getPackedPositionType(0L), objArr);
        boolean sDKAppID = authenticationRequestParameters.getSDKAppID(((String) objArr[0]).intern());
        BuildConfig = (getMessageVersion + 9) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return sDKAppID;
    }

    public /* synthetic */ getErrorCode(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
