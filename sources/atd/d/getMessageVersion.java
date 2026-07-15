package atd.d;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getMessageVersion {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ getMessageVersion[] $VALUES;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResult;
    public static final getMessageVersion GET;
    public static final getMessageVersion POST;
    private static boolean getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static boolean getSDKReferenceNumber;
    private static char[] getSDKTransactionID;
    private boolean mDoOutput;
    private String mValue;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, byte r7, int r8) {
        /*
            int r8 = r8 * 4
            int r8 = r8 + 111
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = atd.d.getMessageVersion.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r3 = -r3
            int r6 = r6 + r3
            int r8 = r8 + 1
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.getMessageVersion.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        ChallengeResult = 1;
        getSDKAppID = 0;
        getMessageVersion = 1;
        getSDKTransactionID();
        Object[] objArr = new Object[1];
        a(TextUtils.getOffsetAfter("", 0) + 127, null, null, "\u0083\u0082\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        a(View.resolveSizeAndState(0, 0, 0) + 127, null, null, "\u0083\u0082\u0081", objArr2);
        GET = new getMessageVersion(strIntern, 0, ((String) objArr2[0]).intern(), false);
        Object[] objArr3 = new Object[1];
        a(126 - ExpandableListView.getPackedPositionChild(0L), null, null, "\u0083\u0086\u0085\u0084", objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        a(127 - View.MeasureSpec.makeMeasureSpec(0, 0), null, null, "\u0083\u0086\u0085\u0084", objArr4);
        POST = new getMessageVersion(strIntern2, 1, ((String) objArr4[0]).intern(), true);
        $VALUES = AuthenticationRequestParameters();
        int i = ChallengeResult + 115;
        getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private getMessageVersion(String str, int i, String str2, boolean z) {
        this.mValue = str2;
        this.mDoOutput = z;
    }

    private static /* synthetic */ getMessageVersion[] AuthenticationRequestParameters() {
        int i = getSDKAppID;
        getMessageVersion[] getmessageversionArr = {GET, POST};
        getMessageVersion = (i + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getmessageversionArr;
    }

    private static void a(int i, String str, int[] iArr, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            int i2 = $11 + 95;
            $10 = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr2 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            $10 = ($11 + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(ExpandableListView.getPackedPositionChild(0L) + 2556, (char) (48598 - KeyEvent.normalizeMetaState(0)), TextUtils.lastIndexOf("", '0', 0) + 32, -390605202, false, $$c((byte) 0, (byte) 0, 0), new Class[]{cls});
                    }
                    cArr3[i3] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(AuthenticationRequestParameters)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(148 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0) + 33, 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        if (getDeviceData) {
            $11 = ($10 + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length2 = bArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length2;
            char[] cArr4 = new char[length2];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i4 = challengeResultTimeout.getSDKAppID;
                int i5 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i4 >= i5) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i4] = (char) (cArr2[bArr[(i5 - 1) - i4] + i] - iIntValue);
                Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(Process.getGidForName("") + 1698, (char) Color.alpha(0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 29, -1620360563, false, $$c((byte) 0, (byte) 0, 1), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
            }
        } else {
            if (!getSDKReferenceNumber) {
                int length3 = iArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                char[] cArr5 = new char[length3];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i6 = challengeResultTimeout.getSDKAppID;
                    int i7 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i6 >= i7) {
                        break;
                    }
                    cArr5[i6] = (char) (cArr2[iArr[(i7 - 1) - i6] - i] - iIntValue);
                    challengeResultTimeout.getSDKAppID = i6 + 1;
                }
                String str4 = new String(cArr5);
                int i8 = $11 + 67;
                $10 = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i8 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int length4 = cArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr6 = new char[length4];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i9 = challengeResultTimeout.getSDKAppID;
                int i10 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i9 >= i10) {
                    objArr[0] = new String(cArr6);
                    return;
                }
                cArr6[i9] = (char) (cArr2[cArr[(i10 - 1) - i9] - i] - iIntValue);
                Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1697 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), TextUtils.indexOf("", "") + 29, -1620360563, false, $$c((byte) 0, (byte) 0, 1), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
            }
        }
    }

    public static boolean getDeviceData(getMessageVersion getmessageversion) {
        if (getmessageversion.equals(GET)) {
            getSDKAppID = (getMessageVersion + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return false;
        }
        getSDKAppID = (getMessageVersion + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return true;
    }

    public static boolean getSDKAppID(getMessageVersion getmessageversion) {
        boolean zEquals;
        int i = getSDKAppID + 15;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            zEquals = getmessageversion.equals(POST);
            int i2 = 18 / 0;
        } else {
            zEquals = getmessageversion.equals(POST);
        }
        getMessageVersion = (getSDKAppID + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return zEquals;
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = new char[]{21880, 21882, 21861, 21857, 21856, 21860};
        AuthenticationRequestParameters = 1286296881;
        getSDKReferenceNumber = true;
        getDeviceData = true;
    }

    public static void init$0() {
        $$a = new byte[]{4, -104, 18, -33};
        $$b = 193;
    }

    public static getMessageVersion valueOf(String str) {
        int i = getSDKAppID + 87;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Enum.valueOf(getMessageVersion.class, str);
            throw null;
        }
        getMessageVersion getmessageversion = (getMessageVersion) Enum.valueOf(getMessageVersion.class, str);
        getMessageVersion = (getSDKAppID + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getmessageversion;
    }

    public static getMessageVersion[] values() {
        getSDKAppID = (getMessageVersion + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getMessageVersion[] getmessageversionArr = (getMessageVersion[]) $VALUES.clone();
        int i = getSDKAppID + 97;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return getmessageversionArr;
        }
        throw null;
    }

    public final String getDeviceData() {
        int i = getSDKAppID;
        int i2 = i + 47;
        getMessageVersion = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        String str = this.mValue;
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        getMessageVersion = (i + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return str;
    }

    public final boolean getSDKAppID() {
        int i = getSDKAppID + 33;
        int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        getMessageVersion = i2;
        int i3 = i % 2;
        boolean z = this.mDoOutput;
        if (i3 == 0) {
            throw null;
        }
        int i4 = i2 + 37;
        getSDKAppID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }
}
