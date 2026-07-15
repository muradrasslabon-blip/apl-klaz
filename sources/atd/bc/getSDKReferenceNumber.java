package atd.bc;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.room.coroutines.f;
import atd.n.getSDKAppID;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int BuildConfig;
    private static boolean ChallengeResult;
    private static int ChallengeResultCancelled;
    private static int ChallengeResultError;
    private static final Charset getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static boolean getSDKEphemeralPublicKey;
    private static char[] getSDKTransactionID;
    private final Charset AuthenticationRequestParameters;
    private final int getSDKReferenceNumber;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, byte r7, short r8) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r6 = r6 * 3
            int r0 = r6 + 1
            byte[] r1 = atd.bc.getSDKReferenceNumber.$$a
            int r8 = r8 * 4
            int r8 = 115 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r7
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L26:
            r3 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r1
            r1 = r5
        L2d:
            int r7 = -r7
            int r8 = r8 + 1
            int r7 = r7 + r1
            r1 = r8
            r8 = r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getSDKReferenceNumber.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        BuildConfig = 0;
        ChallengeResultError = 1;
        ChallengeResultCancelled = 0;
        getMessageVersion = 1;
        getDeviceData();
        ViewConfiguration.getWindowTouchSlop();
        getDeviceData = atd.e.getSDKAppID.getSDKAppID;
        BuildConfig = (ChallengeResultError + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getSDKReferenceNumber(Charset charset, int i) {
        this.AuthenticationRequestParameters = charset;
        this.getSDKReferenceNumber = i;
    }

    private byte[] ChallengeResult(String str) {
        int i = ChallengeResultCancelled + 91;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        Charset charset = this.AuthenticationRequestParameters;
        if (i2 == 0) {
            str.getBytes(charset);
            throw null;
        }
        byte[] bytes = str.getBytes(charset);
        ChallengeResultCancelled = (getMessageVersion + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return bytes;
    }

    private static void a(int i, String str, int[] iArr, String str2, Object[] objArr) throws Throwable {
        int i2;
        char[] cArr;
        int i3;
        char[] cArr2;
        int i4;
        String str3 = str2;
        int i5 = 2;
        int i6 = 0;
        Object bytes = str3;
        if (str3 != null) {
            int i7 = $11 + 65;
            $10 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i7 % 2 != 0) {
                int i8 = 96 / 0;
                bytes = str3.getBytes("ISO-8859-1");
            } else {
                bytes = str3.getBytes("ISO-8859-1");
            }
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr3 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            $11 = ($10 + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i9])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        int iCombineMeasuredStates = View.combineMeasuredStates(i6, i6) + 2555;
                        char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(i6) + 48598);
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 31;
                        byte b = $$a[i6];
                        i4 = i5;
                        byte b2 = (byte) (b - 1);
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(iCombineMeasuredStates, cNormalizeMetaState, maximumDrawingCacheSize, -390605202, false, $$c(b2, b2, b), new Class[]{cls});
                    } else {
                        i4 = i5;
                    }
                    cArr4[i9] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i9++;
                    i5 = i4;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        }
        int i10 = i5;
        Object[] objArr3 = {Integer.valueOf(getSDKAppID)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((Process.myTid() >> 22) + 147, (char) View.combineMeasuredStates(0, 0), 31 - ExpandableListView.getPackedPositionChild(0L), 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        if (ChallengeResult) {
            int i11 = $10 + 67;
            $11 = i11 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i11 % 2 == 0) {
                int length2 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length2;
                cArr2 = new char[length2];
                i3 = 0;
            } else {
                i3 = 0;
                int length3 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                cArr2 = new char[length3];
            }
            challengeResultTimeout.getSDKAppID = i3;
            while (true) {
                int i12 = challengeResultTimeout.getSDKAppID;
                int i13 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i12 >= i13) {
                    objArr[0] = new String(cArr2);
                    return;
                }
                cArr2[i12] = (char) (cArr3[bArr[(i13 - 1) - i12] + i] - iIntValue);
                Object[] objArr4 = new Object[i10];
                objArr4[1] = challengeResultTimeout;
                objArr4[0] = challengeResultTimeout;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID3 == null) {
                    int i14 = 1698 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                    int maximumDrawingCacheSize2 = 29 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte b3 = (byte) ($$a[0] - 1);
                    byte b4 = b3;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(i14, capsMode, maximumDrawingCacheSize2, -1620360563, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                i10 = 2;
            }
        } else if (getSDKEphemeralPublicKey) {
            int i15 = $11 + 117;
            $10 = i15 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i15 % 2 != 0) {
                int length4 = charArray.length;
                challengeResultTimeout.AuthenticationRequestParameters = length4;
                cArr = new char[length4];
                i2 = 0;
            } else {
                i2 = 0;
                int length5 = charArray.length;
                challengeResultTimeout.AuthenticationRequestParameters = length5;
                cArr = new char[length5];
            }
            challengeResultTimeout.getSDKAppID = i2;
            while (true) {
                int i16 = challengeResultTimeout.getSDKAppID;
                int i17 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i16 >= i17) {
                    objArr[0] = new String(cArr);
                    return;
                }
                cArr[i16] = (char) (cArr3[charArray[(i17 - 1) - i16] - i] - iIntValue);
                Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID4 == null) {
                    int i18 = 1697 - (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 29;
                    byte b5 = (byte) ($$a[0] - 1);
                    byte b6 = b5;
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(i18, jumpTapTimeout, scrollBarFadeDuration, -1620360563, false, $$c(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
            }
        } else {
            int length6 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length6;
            char[] cArr5 = new char[length6];
            challengeResultTimeout.getSDKAppID = 0;
            $10 = ($11 + 41) % UserVerificationMethods.USER_VERIFY_PATTERN;
            while (true) {
                int i19 = challengeResultTimeout.getSDKAppID;
                int i20 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i19 >= i20) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i19] = (char) (cArr3[iArr[(i20 - 1) - i19] - i] - iIntValue);
                    challengeResultTimeout.getSDKAppID = i19 + 1;
                }
            }
        }
    }

    public static void getDeviceData() {
        getSDKTransactionID = new char[]{21763, 21705, 21788, 21734, 21746, 21791, 21766, 21823, 21789, 21760, 21745, 21758, 21762, 21711, 21710, 21701};
        getSDKAppID = 1286296737;
        getSDKEphemeralPublicKey = true;
        ChallengeResult = true;
    }

    public static getSDKReferenceNumber getSDKAppID(Charset charset) {
        getMessageVersion = (ChallengeResultCancelled + 9) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) getSDKReferenceNumber(-2013422705, new Object[]{charset, new int[]{11}}, getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), 2013422706);
        ChallengeResultCancelled = (getMessageVersion + 77) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getsdkreferencenumber;
    }

    public static /* synthetic */ Object getSDKReferenceNumber(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i3)) | i9 | (~(i8 | i3));
        int i11 = ~i3;
        int i12 = (~(i11 | i8 | i)) | (~(i7 | i11 | i6));
        int i13 = (-1389494272) * i4;
        int i14 = (1623064576 * i5) + i13 + (1843789824 * i2) + ((-42925423) * i12) + (i9 * (-42925423)) + (i10 * (-42925423)) + (1886715248 * i6) + (i * 1886715248) + 940376064;
        int iC = f.c(i5, -904719387, ((-195996979) * i4) + i + i6 + i2);
        int i15 = i9 * 737;
        int i16 = i12 * 737;
        int i17 = i2 * 1590985553;
        int i18 = i4 * (-1025631779);
        int i19 = i5 * 1121679989;
        int iE = f.e(iC, 622657536, i19 + i18 + i17 + i16 + i15 + (i10 * 737) + (i6 * 1590984816) + (i * 1590984816) + 1398186415, -1928134656, (1510801408 * iC) + i14);
        if (iE != 1) {
            if (iE != 2) {
                String str = new String((byte[]) objArr[1], ((getSDKReferenceNumber) objArr[0]).AuthenticationRequestParameters);
                getMessageVersion = (ChallengeResultCancelled + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return str;
            }
            getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) objArr[0];
            String str2 = (String) objArr[1];
            getMessageVersion = (ChallengeResultCancelled + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
            String str3 = (String) getSDKReferenceNumber(-849146359, new Object[]{getsdkreferencenumber, getsdkreferencenumber.getSDKAppID(str2)}, getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), 849146359);
            getMessageVersion = (ChallengeResultCancelled + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return str3;
        }
        Charset charset = (Charset) objArr[0];
        int[] iArr = (int[]) objArr[1];
        int length = iArr.length;
        int i20 = 0;
        int i21 = 0;
        while (i20 <= 0) {
            int i22 = (getMessageVersion + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
            ChallengeResultCancelled = i22;
            int i23 = iArr[0];
            i20++;
            getMessageVersion = (i22 + 67) % UserVerificationMethods.USER_VERIFY_PATTERN;
            i21 = i23;
        }
        return new getSDKReferenceNumber(charset, i21);
    }

    public static getSDKReferenceNumber getSDKTransactionID() {
        ChallengeResultCancelled = (getMessageVersion + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKReferenceNumber getsdkreferencenumber = (getSDKReferenceNumber) getSDKReferenceNumber(-2013422705, new Object[]{getDeviceData, new int[]{11}}, getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), 2013422706);
        int i = ChallengeResultCancelled + FacebookMediationAdapter.ERROR_NULL_CONTEXT;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return getsdkreferencenumber;
        }
        throw null;
    }

    public static void init$0() {
        $$a = new byte[]{1, 2, 88, 62};
        $$b = TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK;
    }

    public final JSONObject AuthenticationRequestParameters(String str) {
        JSONObject jSONObject = new JSONObject(getDeviceData(str));
        int i = getMessageVersion + 3;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return jSONObject;
        }
        throw null;
    }

    private static byte[] getDeviceData(byte[] bArr) {
        int i = ChallengeResultCancelled + 39;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        try {
            bArr = i % 2 == 0 ? Base64.decode(bArr, FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS) : Base64.decode(bArr, 8);
            return bArr;
        } catch (IllegalArgumentException unused) {
            return Base64.decode(bArr, 0);
        }
    }

    public final String getDeviceData(String str) {
        return (String) getSDKReferenceNumber(106455532, new Object[]{this, str}, getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), -106455530);
    }

    private String AuthenticationRequestParameters(byte[] bArr) {
        String str = new String(bArr, this.AuthenticationRequestParameters);
        int i = ChallengeResultCancelled + FacebookMediationAdapter.ERROR_NULL_CONTEXT;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 93 / 0;
        }
        return str;
    }

    public final Charset getSDKAppID() {
        int i = getMessageVersion;
        Charset charset = this.AuthenticationRequestParameters;
        ChallengeResultCancelled = (i + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return charset;
    }

    public final String getSDKAppID(byte[] bArr) {
        getMessageVersion = (ChallengeResultCancelled + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String strAuthenticationRequestParameters = AuthenticationRequestParameters(getSDKTransactionID(bArr));
        ChallengeResultCancelled = (getMessageVersion + 19) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strAuthenticationRequestParameters;
    }

    public final byte[] getSDKAppID(String str) {
        int i = ChallengeResultCancelled + 99;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        byte[] bArrChallengeResult = ChallengeResult(str);
        if (i2 != 0) {
            return getDeviceData(bArrChallengeResult);
        }
        getDeviceData(bArrChallengeResult);
        throw null;
    }

    public final byte[] getSDKTransactionID(byte[] bArr) {
        int i = getMessageVersion + 65;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        int i3 = this.getSDKReferenceNumber;
        if (i2 != 0) {
            Base64.encode(bArr, i3);
            throw null;
        }
        byte[] bArrEncode = Base64.encode(bArr, i3);
        int i4 = ChallengeResultCancelled + 41;
        getMessageVersion = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 != 0) {
            return bArrEncode;
        }
        throw null;
    }

    public final String getSDKTransactionID(String str) {
        int i = getMessageVersion + 27;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        byte[] bytes = str.getBytes(this.AuthenticationRequestParameters);
        if (i2 != 0) {
            getSDKAppID(bytes);
            throw null;
        }
        String sDKAppID = getSDKAppID(bytes);
        int i3 = getMessageVersion + 123;
        ChallengeResultCancelled = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 != 0) {
            int i4 = 92 / 0;
        }
        return sDKAppID;
    }

    private static getSDKReferenceNumber getSDKTransactionID(Charset charset, int... iArr) {
        return (getSDKReferenceNumber) getSDKReferenceNumber(-2013422705, new Object[]{charset, iArr}, getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), 2013422706);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004b, code lost:
    
        if (r6.matches(((java.lang.String) r5[0]).intern()) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0031, code lost:
    
        if (r6.matches(((java.lang.String) r5[0]).intern()) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean getSDKReferenceNumber(java.lang.String r6) throws java.lang.Throwable {
        /*
            int r0 = atd.bc.getSDKReferenceNumber.getMessageVersion
            int r1 = r0 + 47
            int r1 = r1 % 128
            atd.bc.getSDKReferenceNumber.ChallengeResultCancelled = r1
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L4f
            int r0 = r0 + 119
            int r3 = r0 % 128
            atd.bc.getSDKReferenceNumber.ChallengeResultCancelled = r3
            int r0 = r0 % 2
            java.lang.String r3 = "\u0090\u008f\u008e\u008d\u008c\u0085\u008b\u008a\u0085\u0089\u0088\u0085\u0087\u0086\u0085\u0084\u0083\u0082\u0081"
            r4 = 0
            if (r0 == 0) goto L34
            r0 = 10
            int r5 = android.view.View.combineMeasuredStates(r1, r2)
            int r0 = r0 / r5
            java.lang.Object[] r5 = new java.lang.Object[r1]
            a(r0, r4, r4, r3, r5)
            r0 = r5[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.matches(r0)
            if (r6 == 0) goto L4e
            goto L4f
        L34:
            int r0 = android.view.View.combineMeasuredStates(r2, r2)
            int r0 = 127 - r0
            java.lang.Object[] r5 = new java.lang.Object[r1]
            a(r0, r4, r4, r3, r5)
            r0 = r5[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.matches(r0)
            if (r6 == 0) goto L4e
            goto L4f
        L4e:
            return r2
        L4f:
            int r6 = atd.bc.getSDKReferenceNumber.getMessageVersion
            int r6 = r6 + 73
            int r0 = r6 % 128
            atd.bc.getSDKReferenceNumber.ChallengeResultCancelled = r0
            int r6 = r6 % 2
            if (r6 == 0) goto L5d
            r6 = 6
            int r6 = r6 / r2
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getSDKReferenceNumber.getSDKReferenceNumber(java.lang.String):boolean");
    }

    private String getSDKReferenceNumber(byte[] bArr) {
        return (String) getSDKReferenceNumber(-849146359, new Object[]{this, bArr}, getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), getSDKAppID.getSDKReferenceNumber.getDeviceData(), 849146359);
    }
}
