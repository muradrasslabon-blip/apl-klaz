package atd.as;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.ChallengeResultError;
import com.adyen.threeds2.Warning;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData implements Warning {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResult;
    private static char[] getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    public static final getDeviceData getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r5, byte r6, int r7) {
        /*
            int r5 = r5 * 4
            int r5 = r5 + 4
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = atd.as.getDeviceData.$$a
            int r7 = 110 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            r4 = r1[r5]
            int r3 = r3 + 1
        L24:
            int r4 = -r4
            int r7 = r7 + r4
            int r5 = r5 + 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getDeviceData.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKReferenceNumber = 0;
        ChallengeResult = 1;
        getSDKAppID = 0;
        AuthenticationRequestParameters = 1;
        getSDKReferenceNumber();
        getSDKTransactionID = new getDeviceData();
        int i = getSDKReferenceNumber + 55;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private getDeviceData() {
    }

    private static void a(int[] iArr, String str, boolean z, Object[] objArr) throws Throwable {
        int i;
        char[] cArr;
        char c;
        byte[] bArr;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            $10 = ($11 + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr2 = (byte[]) bytes;
        ChallengeResultError challengeResultError = new ChallengeResultError();
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr2 = getDeviceData;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            i = 2;
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(754517312);
                    if (sDKTransactionID == null) {
                        bArr = bArr2;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2943 - Color.green(0), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 37 - View.resolveSize(0, 0), -258931888, false, $$c((byte) 0, (byte) 0, 3), new Class[]{cls});
                    } else {
                        bArr = bArr2;
                    }
                    cArr3[i6] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i6++;
                    bArr2 = bArr;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        } else {
            i = 2;
        }
        byte[] bArr3 = bArr2;
        char[] cArr4 = new char[i3];
        System.arraycopy(cArr2, i2, cArr4, 0, i3);
        if (bArr3 != null) {
            int i7 = $11 + 95;
            int i8 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
            $10 = i8;
            if (i7 % 2 != 0) {
                cArr = new char[i3];
                challengeResultError.AuthenticationRequestParameters = 1;
                c = 1;
            } else {
                cArr = new char[i3];
                challengeResultError.AuthenticationRequestParameters = 0;
                c = 0;
            }
            $11 = (i8 + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
            while (true) {
                int i9 = challengeResultError.AuthenticationRequestParameters;
                if (i9 >= i3) {
                    break;
                }
                $11 = ($10 + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (bArr3[i9] == 1) {
                    char c2 = cArr4[i9];
                    Object[] objArr3 = new Object[i];
                    objArr3[1] = Integer.valueOf(c);
                    objArr3[0] = Integer.valueOf(c2);
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(788825057);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3095 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (14367 - (ViewConfiguration.getWindowTouchSlop() >> 8)), 19 - (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), -210991631, false, $$c((byte) 0, (byte) 0, 2), new Class[]{cls, cls});
                    }
                    cArr[i9] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr4[i9]), Integer.valueOf(c)};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-565071239);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getTapTimeout() >> 16) + 2774, (char) (13060 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 25 - KeyEvent.getDeadChar(0, 0), 37336169, false, $$c((byte) 0, (byte) 0, 0), new Class[]{cls, cls});
                    }
                    cArr[i9] = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
                }
                c = cArr[challengeResultError.AuthenticationRequestParameters];
                Object[] objArr5 = {challengeResultError, challengeResultError};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(2107237619);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2277 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) ('\"' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getFadingEdgeLength() >> 16) + 34, -1577983261, false, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
                i = 2;
            }
            cArr4 = cArr;
        }
        if (i5 > 0) {
            char[] cArr5 = new char[i3];
            System.arraycopy(cArr4, 0, cArr5, 0, i3);
            int i10 = i3 - i5;
            System.arraycopy(cArr5, 0, cArr4, i10, i5);
            System.arraycopy(cArr5, i5, cArr4, 0, i10);
        }
        if (z) {
            char[] cArr6 = new char[i3];
            challengeResultError.AuthenticationRequestParameters = 0;
            while (true) {
                int i11 = challengeResultError.AuthenticationRequestParameters;
                if (i11 >= i3) {
                    break;
                }
                int i12 = $11 + 91;
                $10 = i12 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i12 % 2 != 0) {
                    cArr6[i11] = cArr4[i3 - i11];
                } else {
                    cArr6[i11] = cArr4[(i3 - i11) - 1];
                    i11++;
                }
                challengeResultError.AuthenticationRequestParameters = i11;
            }
            $11 = ($10 + 3) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr4 = cArr6;
        }
        if (i4 > 0) {
            $10 = ($11 + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
            challengeResultError.AuthenticationRequestParameters = 0;
            while (true) {
                int i13 = challengeResultError.AuthenticationRequestParameters;
                if (i13 >= i3) {
                    break;
                }
                cArr4[i13] = (char) (cArr4[i13] - iArr[2]);
                challengeResultError.AuthenticationRequestParameters = i13 + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    public static void getSDKReferenceNumber() {
        getDeviceData = new char[]{63412, 63237, 63251, 63237, 63463, 63326, 63323, 63322, 63324, 63294, 63286, 63343, 63289, 63286, 63314, 63322, 63294, 63248, 63304, 63312, 63281, 63273, 63248, 63294, 63324, 63325, 63317, 63314, 63321, 63322, 63317, 63287, 63292, 63314, 63287, 63264, 63318, 63340};
    }

    public static void init$0() {
        $$a = new byte[]{5, 96, -35, 91};
        $$b = 229;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        Object obj;
        int i = getSDKAppID + 35;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            a(new int[]{0, 4, 71, 3}, "\u0001\u0001\u0000\u0001", true, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(new int[]{0, 4, 71, 3}, "\u0001\u0001\u0000\u0001", true, objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern();
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        Object obj;
        int i = getSDKAppID + 19;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            a(new int[]{4, 34, FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION, 17}, "\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", true, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(new int[]{4, 34, FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION, 17}, "\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", false, objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern();
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        int i = getSDKAppID + 97;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Warning.Severity severity = Warning.Severity.LOW;
            throw null;
        }
        Warning.Severity severity2 = Warning.Severity.MEDIUM;
        int i2 = AuthenticationRequestParameters + 123;
        getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return severity2;
        }
        throw null;
    }
}
