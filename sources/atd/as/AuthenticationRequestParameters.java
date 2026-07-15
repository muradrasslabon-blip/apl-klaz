package atd.as;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.Warning;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters implements Warning {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    public static final AuthenticationRequestParameters getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static int[] getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, byte r7, int r8) {
        /*
            int r8 = r8 + 4
            int r7 = 114 - r7
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = atd.as.AuthenticationRequestParameters.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2c
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.AuthenticationRequestParameters.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKReferenceNumber = 0;
        getSDKEphemeralPublicKey = 1;
        AuthenticationRequestParameters = 0;
        getDeviceData = 1;
        AuthenticationRequestParameters();
        getSDKAppID = new AuthenticationRequestParameters();
        getSDKReferenceNumber = (getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private AuthenticationRequestParameters() {
    }

    public static void AuthenticationRequestParameters() {
        getSDKTransactionID = new int[]{-851119704, -421953732, -408669590, -160498718, 2031320739, 801294487, 783987709, -1363428743, -232973081, -388191617, 182333366, 1242627485, 996692265, -1400834124, 1730931863, -2143602657, 1546284704, -755410443};
    }

    private static void a(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        byte b;
        char[] cArr;
        int length;
        int[] iArr2;
        int i4;
        byte b2;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr2 = new char[4];
        byte b3 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        if (iArr3 != null) {
            int i5 = $11 + 51;
            $10 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i5 % 2 != 0) {
                length = iArr3.length;
                iArr2 = new int[length];
                i4 = 1;
            } else {
                length = iArr3.length;
                iArr2 = new int[length];
                i4 = 0;
            }
            i2 = -1667528016;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i4])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID == null) {
                        b2 = b3;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(Color.red(0) + 2223, (char) ((AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 53069), 21 - (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 1089703072, false, $$c(0, (byte) 0, -1), new Class[]{cls});
                    } else {
                        b2 = b3;
                    }
                    iArr2[i4] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    i4++;
                    b3 = b2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr2;
        } else {
            i2 = -1667528016;
        }
        byte b4 = b3;
        byte b5 = 1;
        int length2 = iArr3.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = getSDKTransactionID;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i6 = 0;
            while (i6 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i6])};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i2);
                if (sDKTransactionID2 == null) {
                    cArr = cArr2;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2223 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (53070 - (Process.myTid() >> 22)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 21, 1089703072, false, $$c(0, (byte) 0, -1), new Class[]{cls});
                } else {
                    cArr = cArr2;
                }
                iArr6[i6] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                i6++;
                cArr2 = cArr;
            }
            iArr5 = iArr6;
        }
        char[] cArr4 = cArr2;
        int i7 = 16;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i8 = getmessageversion.getSDKAppID;
            if (i8 >= iArr.length) {
                String str = new String(cArr3, 0, i);
                $10 = ($11 + 19) % UserVerificationMethods.USER_VERIFY_PATTERN;
                objArr[0] = str;
                return;
            }
            int i9 = iArr[i8];
            char c = (char) (i9 >> 16);
            cArr4[0] = c;
            char c2 = (char) i9;
            cArr4[b5] = c2;
            char c3 = (char) (iArr[i8 + 1] >> 16);
            cArr4[b4] = c3;
            char c4 = (char) iArr[i8 + 1];
            cArr4[3] = c4;
            getmessageversion.getDeviceData = (c << 16) + c2;
            getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i10 = 0;
            while (true) {
                i3 = getmessageversion.getDeviceData;
                if (i10 >= i7) {
                    break;
                }
                int i11 = i3 ^ iArr4[i10];
                getmessageversion.getDeviceData = i11;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i11);
                Object[] objArr4 = new Object[4];
                objArr4[3] = getmessageversion;
                objArr4[b4] = getmessageversion;
                objArr4[b5] = Integer.valueOf(sDKReferenceNumber);
                objArr4[0] = getmessageversion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(TextUtils.getOffsetBefore("", 0) + 2386, (char) TextUtils.getOffsetAfter("", 0), View.combineMeasuredStates(0, 0) + 19, -2040903174, false, $$c(0, b4, -1), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i10++;
                $10 = ($11 + 3) % UserVerificationMethods.USER_VERIFY_PATTERN;
                b4 = 2;
                i7 = 16;
            }
            int i12 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i12;
            getmessageversion.AuthenticationRequestParameters = i3;
            i7 = 16;
            int i13 = i3 ^ iArr4[16];
            getmessageversion.AuthenticationRequestParameters = i13;
            int i14 = i12 ^ iArr4[17];
            getmessageversion.getDeviceData = i14;
            cArr4[0] = (char) (i14 >>> 16);
            cArr4[b5] = (char) i14;
            cArr4[2] = (char) (i13 >>> 16);
            cArr4[3] = (char) i13;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i15 = getmessageversion.getSDKAppID;
            cArr3[i15 * 2] = cArr4[0];
            cArr3[(i15 * 2) + 1] = cArr4[b5];
            cArr3[(i15 * 2) + 2] = cArr4[2];
            cArr3[(i15 * 2) + 3] = cArr4[3];
            Object[] objArr5 = new Object[2];
            objArr5[b5] = getmessageversion;
            objArr5[0] = getmessageversion;
            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID4 == null) {
                b = b5;
                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1860 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), ((byte) KeyEvent.getModifierMetaStateMask()) + 41, -562771681, false, $$c(0, b, -1), new Class[]{Object.class, Object.class});
            } else {
                b = b5;
            }
            ((Method) sDKTransactionID4).invoke(null, objArr5);
            b5 = b;
            b4 = 2;
        }
    }

    public static void init$0() {
        $$a = new byte[]{123, -86, -87, -12};
        $$b = 149;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        Object obj;
        int i = getDeviceData + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            a(new int[]{-1572010179, -1731011850}, 5 >>> (ViewConfiguration.getTouchSlop() - 109), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(new int[]{-1572010179, -1731011850}, (ViewConfiguration.getTouchSlop() >> 8) + 4, objArr2);
            obj = objArr2[0];
        }
        String strIntern = ((String) obj).intern();
        int i2 = AuthenticationRequestParameters + 19;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
        return strIntern;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        AuthenticationRequestParameters = (getDeviceData + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(new int[]{1346857284, -2028572474, -1168972690, 497622070, 508665649, 1702723798, -166682928, 2010316350, -318925090, -1644613244, 2061611310, 1448529258, 258191374, -806828339, 781825373, 1821084182, 1022367095, -1902095415, -252843836, -2018235802, -534506465, 1640897041}, 41 - (ViewConfiguration.getScrollBarSize() >> 8), objArr);
        String strIntern = ((String) objArr[0]).intern();
        AuthenticationRequestParameters = (getDeviceData + 105) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        AuthenticationRequestParameters = (getDeviceData + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Warning.Severity severity = Warning.Severity.HIGH;
        int i = AuthenticationRequestParameters + 49;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return severity;
        }
        throw null;
    }
}
