package atd.as;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.onCompletion;
import com.adyen.threeds2.Warning;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID implements getSDKTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static char getSDKReferenceNumber;
    public static final getSDKAppID getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r6 = r6 + 68
            int r8 = r8 * 2
            int r0 = 1 - r8
            int r7 = r7 + 4
            byte[] r1 = atd.as.getSDKAppID.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getSDKAppID.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        BuildConfig = 0;
        ChallengeResult = 1;
        getDeviceData = 0;
        getMessageVersion = 1;
        AuthenticationRequestParameters();
        getSDKTransactionID = new getSDKAppID();
        ChallengeResult = (BuildConfig + 97) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getSDKAppID() {
    }

    public static void AuthenticationRequestParameters() {
        AuthenticationRequestParameters = 1905653906042338631L;
        getSDKAppID = -2038612665;
        getSDKReferenceNumber = (char) 52059;
    }

    private static void a(String str, String str2, String str3, int i, char c, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        int i3 = $10 + 121;
        $11 = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i4 = 2;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            $11 = ($10 + 89) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        onCompletion oncompletion = new onCompletion();
        int length = charArray3.length;
        char[] cArr2 = new char[length];
        int length2 = cArr.length;
        char[] cArr3 = new char[length2];
        System.arraycopy(charArray3, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c);
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        oncompletion.getDeviceData = 0;
        $10 = ($11 + 19) % UserVerificationMethods.USER_VERIFY_PATTERN;
        while (oncompletion.getDeviceData < length3) {
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(TextUtils.lastIndexOf("", '0', 0, 0) + 2070, (char) (44657 - (KeyEvent.getMaxKeyCode() >> 16)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 32, -397560981, false, $$c((byte) 49, (byte) -1, (byte) 0), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    i2 = i4;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3095 - View.getDefaultSize(0, 0), (char) (Drawable.resolveOpacity(0, 0) + 14367), (KeyEvent.getMaxKeyCode() >> 16) + 18, -1211924053, false, $$c((byte) 50, (byte) -1, (byte) 0), new Class[]{Object.class});
                } else {
                    i2 = i4;
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(obj, objArr3)).intValue();
                int i5 = cArr2[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(i5);
                objArr4[0] = oncompletion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(KeyEvent.keyCodeFromString("") + 1428, (char) (Process.myTid() >> 22), 30 - (ViewConfiguration.getTouchSlop() >> 8), -1183253656, false, $$c((byte) 51, (byte) -1, (byte) 0), new Class[]{Object.class, cls, cls});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                int i6 = cArr2[iIntValue2] * 32718;
                int i7 = i2;
                Object[] objArr5 = new Object[i7];
                objArr5[1] = Integer.valueOf(cArr3[iIntValue]);
                objArr5[0] = Integer.valueOf(i6);
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2774 - (Process.myTid() >> 22), (char) (13061 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 25, -320602145, false, $$c((byte) 0, (byte) -1, (byte) 0), new Class[]{cls, cls});
                }
                cArr3[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr2[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i8 = oncompletion.getDeviceData;
                cArr4[i8] = (char) (((((long) (r2 ^ charArray2[i8])) ^ (AuthenticationRequestParameters ^ 1905653906042338631L)) ^ ((long) ((int) (((long) getSDKAppID) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getSDKReferenceNumber) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i8 + 1;
                i4 = i7;
                obj = null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr4);
        $10 = ($11 + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
        objArr[0] = str4;
    }

    public static void init$0() {
        $$a = new byte[]{22, 72, -28, -123};
        $$b = 225;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        getMessageVersion = (getDeviceData + 7) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a("\u0000\u0000\u0000\u0000", "郓頞⇟\ue533", "뫚ﻈ댑ଶ", (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) (TextUtils.getTrimmedLength("") + 13089), objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i = getMessageVersion + 9;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        Object obj;
        int i = getMessageVersion + 47;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            a("\u0000\u0000\u0000\u0000", "䮆䡄ꈍ羓", "슽뀎恹\u1cca妵綈뙓㼴ᎇ鶐괬幤\uf2f2⅟䅻㭦侖櫩䁦ᾤ퐇\uec2b\ue397姙ᚯ◗\ue019\ue27e", ViewConfiguration.getTapTimeout() >>> 98, (char) (37794 / KeyEvent.keyCodeFromString("")), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a("\u0000\u0000\u0000\u0000", "䮆䡄ꈍ羓", "슽뀎恹\u1cca妵綈뙓㼴ᎇ鶐괬幤\uf2f2⅟䅻㭦侖櫩䁦ᾤ퐇\uec2b\ue397姙ᚯ◗\ue019\ue27e", ViewConfiguration.getTapTimeout() >> 16, (char) (KeyEvent.keyCodeFromString("") + 37794), objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        getMessageVersion = (getDeviceData + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        Warning.Severity severity;
        int i = getDeviceData + 55;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            severity = Warning.Severity.MEDIUM;
            int i2 = 60 / 0;
        } else {
            severity = Warning.Severity.MEDIUM;
        }
        int i3 = getMessageVersion + 69;
        getDeviceData = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return severity;
        }
        throw null;
    }
}
