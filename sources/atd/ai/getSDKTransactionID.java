package atd.ai;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.getMessageVersion;
import atd.e.ChallengeResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.security.Signature;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class getSDKTransactionID extends getSDKAppID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int[] getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r7 = 114 - r7
            int r8 = r8 * 3
            int r0 = r8 + 1
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r1 = atd.ai.getSDKTransactionID.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r7
            r7 = r6
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r1
            int r7 = r7 + 1
            r1 = r7
            r7 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ai.getSDKTransactionID.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        AuthenticationRequestParameters = 1;
        getSDKReferenceNumber = 0;
        getDeviceData = 1;
        getSDKTransactionID();
        PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        AuthenticationRequestParameters = (getSDKAppID + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private static void a(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        char c;
        char[] cArr;
        int[] iArr2;
        long j;
        getMessageVersion getmessageversion = new getMessageVersion();
        char[] cArr2 = new char[4];
        int i4 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        int i5 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            i2 = 53070;
            int[] iArr4 = new int[length];
            int i6 = 0;
            i3 = -1667528016;
            while (i6 < length) {
                int i7 = i4;
                int i8 = $10 + 41;
                $11 = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i8 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i6])};
                        Object sDKTransactionID = ChallengeResult.getSDKTransactionID(-1667528016);
                        if (sDKTransactionID == null) {
                            int iAlpha = Color.alpha(i5) + 2223;
                            char cResolveOpacity = (char) (53070 - Drawable.resolveOpacity(i5, i5));
                            int mode = 21 - View.MeasureSpec.getMode(i5);
                            byte b = $$a[i7];
                            byte b2 = b;
                            sDKTransactionID = ChallengeResult.getDeviceData(iAlpha, cResolveOpacity, mode, 1089703072, false, $$c(b, b2, b2), new Class[]{cls});
                        }
                        iArr4[i6] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                        i6 %= 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(iArr3[i6])};
                    Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID2 == null) {
                        int offsetBefore = 2223 - TextUtils.getOffsetBefore("", 0);
                        char cIndexOf = (char) (53069 - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        int jumpTapTimeout = 21 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                        byte b3 = $$a[i7];
                        byte b4 = b3;
                        sDKTransactionID2 = ChallengeResult.getDeviceData(offsetBefore, cIndexOf, jumpTapTimeout, 1089703072, false, $$c(b3, b4, b4), new Class[]{cls});
                    }
                    iArr4[i6] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i6++;
                }
                i4 = i7;
                i5 = 0;
            }
            iArr3 = iArr4;
        } else {
            i2 = 53070;
            i3 = -1667528016;
        }
        int i9 = i4;
        int i10 = 16;
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = getSDKTransactionID;
        long j2 = 0;
        if (iArr6 != null) {
            $11 = ($10 + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i11 = 0;
            while (i11 < length3) {
                Object[] objArr4 = {Integer.valueOf(iArr6[i11])};
                Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(i3);
                if (sDKTransactionID3 == null) {
                    int minimumFlingVelocity = 2223 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    j = j2;
                    char packedPositionType = (char) (ExpandableListView.getPackedPositionType(j2) + i2);
                    int mirror = AndroidCharacter.getMirror('0') - 27;
                    byte b5 = $$a[i9];
                    cArr = cArr2;
                    byte b6 = b5;
                    iArr2 = iArr6;
                    sDKTransactionID3 = ChallengeResult.getDeviceData(minimumFlingVelocity, packedPositionType, mirror, 1089703072, false, $$c(b5, b6, b6), new Class[]{cls});
                } else {
                    cArr = cArr2;
                    iArr2 = iArr6;
                    j = j2;
                }
                iArr7[i11] = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                i11++;
                j2 = j;
                cArr2 = cArr;
                iArr6 = iArr2;
            }
            iArr6 = iArr7;
        }
        char[] cArr4 = cArr2;
        long j3 = j2;
        char c2 = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i12 = getmessageversion.getSDKAppID;
            if (i12 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i);
                return;
            }
            int i13 = iArr[i12];
            char c3 = (char) (i13 >> 16);
            cArr4[c2] = c3;
            char c4 = (char) i13;
            char c5 = 1;
            cArr4[1] = c4;
            char c6 = (char) (iArr[i12 + 1] >> 16);
            cArr4[i9] = c6;
            char c7 = (char) iArr[i12 + 1];
            cArr4[3] = c7;
            getmessageversion.getDeviceData = (c3 << 16) + c4;
            getmessageversion.AuthenticationRequestParameters = (c6 << 16) + c7;
            getMessageVersion.getSDKTransactionID(iArr5);
            int i14 = 0;
            while (i14 < i10) {
                int i15 = $10 + 29;
                $11 = i15 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i16 = i15 % 2;
                int i17 = getmessageversion.getDeviceData;
                if (i16 == 0) {
                    int i18 = iArr5[i14] ^ i17;
                    getmessageversion.getDeviceData = i18;
                    int sDKReferenceNumber = getMessageVersion.getSDKReferenceNumber(i18);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = getmessageversion;
                    objArr5[i9] = getmessageversion;
                    objArr5[c5] = Integer.valueOf(sDKReferenceNumber);
                    objArr5[0] = getmessageversion;
                    Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(1513246698);
                    if (sDKTransactionID4 == null) {
                        int iIndexOf = 2385 - TextUtils.indexOf((CharSequence) "", '0', 0);
                        char mirror2 = (char) ('0' - AndroidCharacter.getMirror('0'));
                        int windowTouchSlop = 19 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte b7 = $$a[i9];
                        byte b8 = b7;
                        sDKTransactionID4 = ChallengeResult.getDeviceData(iIndexOf, mirror2, windowTouchSlop, -2040903174, false, $$c(b8, (byte) (b8 + 2), b7), new Class[]{Object.class, cls, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                    getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                    getmessageversion.AuthenticationRequestParameters = iIntValue;
                    i14 += 73;
                } else {
                    int i19 = iArr5[i14] ^ i17;
                    getmessageversion.getDeviceData = i19;
                    int sDKReferenceNumber2 = getMessageVersion.getSDKReferenceNumber(i19);
                    Object[] objArr6 = new Object[4];
                    objArr6[3] = getmessageversion;
                    objArr6[i9] = getmessageversion;
                    objArr6[c5] = Integer.valueOf(sDKReferenceNumber2);
                    objArr6[0] = getmessageversion;
                    Object sDKTransactionID5 = ChallengeResult.getSDKTransactionID(1513246698);
                    if (sDKTransactionID5 == null) {
                        int mirror3 = AndroidCharacter.getMirror('0') + 2338;
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int i20 = (ExpandableListView.getPackedPositionForGroup(0) > j3 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j3 ? 0 : -1)) + 19;
                        byte b9 = $$a[i9];
                        byte b10 = b9;
                        c = c5;
                        sDKTransactionID5 = ChallengeResult.getDeviceData(mirror3, scrollBarFadeDuration, i20, -2040903174, false, $$c(b10, (byte) (b10 + 2), b9), new Class[]{Object.class, cls, Object.class, Object.class});
                    } else {
                        c = c5;
                    }
                    int iIntValue2 = ((Integer) ((Method) sDKTransactionID5).invoke(null, objArr6)).intValue();
                    getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                    getmessageversion.AuthenticationRequestParameters = iIntValue2;
                    i14++;
                    c5 = c;
                }
                i10 = 16;
            }
            char c8 = c5;
            int i21 = getmessageversion.getDeviceData;
            int i22 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i22;
            getmessageversion.AuthenticationRequestParameters = i21;
            i10 = 16;
            int i23 = i21 ^ iArr5[16];
            getmessageversion.AuthenticationRequestParameters = i23;
            int i24 = i22 ^ iArr5[17];
            getmessageversion.getDeviceData = i24;
            cArr4[0] = (char) (i24 >>> 16);
            cArr4[c8] = (char) i24;
            cArr4[i9] = (char) (i23 >>> 16);
            cArr4[3] = (char) i23;
            getMessageVersion.getSDKTransactionID(iArr5);
            int i25 = getmessageversion.getSDKAppID;
            cArr3[i25 * 2] = cArr4[0];
            cArr3[(i25 * 2) + 1] = cArr4[c8];
            cArr3[(i25 * 2) + 2] = cArr4[i9];
            cArr3[(i25 * 2) + 3] = cArr4[3];
            Object[] objArr7 = new Object[i9];
            objArr7[c8] = getmessageversion;
            objArr7[0] = getmessageversion;
            Object sDKTransactionID6 = ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID6 == null) {
                int iGreen = Color.green(0) + 1861;
                char cBlue = (char) Color.blue(0);
                int defaultSize = 40 - View.getDefaultSize(0, 0);
                i9 = 2;
                byte b11 = $$a[2];
                byte b12 = b11;
                sDKTransactionID6 = ChallengeResult.getDeviceData(iGreen, cBlue, defaultSize, -562771681, false, $$c(b12, (byte) (b12 + 1), b11), new Class[]{Object.class, Object.class});
            } else {
                i9 = 2;
            }
            ((Method) sDKTransactionID6).invoke(null, objArr7);
            $11 = ($10 + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
            c2 = 0;
        }
    }

    private static Signature getDeviceData() throws Throwable {
        getSDKReferenceNumber = (getDeviceData + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(new int[]{1735614676, -1180647564, 610656340, -2064119757, 415415797, 1003403943, -1817954971, 1509373078}, 15 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr);
        Signature signature = Signature.getInstance(((String) objArr[0]).intern());
        getDeviceData = (getSDKReferenceNumber + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return signature;
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = new int[]{-201318664, -300310140, -1019876102, 1227826660, 1765034109, 77237235, -42630540, 661442705, 1339084389, 363094085, -726198685, 2130209616, 2061186343, -1156312694, -1985974882, -2067369660, 2113216448, -1561006930};
    }

    public static void init$0() {
        $$a = new byte[]{26, 112, 0, -80};
        $$b = 31;
    }

    @Override // atd.ad.AuthenticationRequestParameters
    public final String AuthenticationRequestParameters() throws Throwable {
        getDeviceData = (getSDKReferenceNumber + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(new int[]{-1895200293, -1799315048, 701461534, -1358230158}, 5 - View.MeasureSpec.getSize(0), objArr);
        String strIntern = ((String) objArr[0]).intern();
        getSDKReferenceNumber = (getDeviceData + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // atd.ai.getSDKAppID
    public final boolean getDeviceData(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws Throwable {
        getDeviceData = (getSDKReferenceNumber + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Signature deviceData = getDeviceData();
        deviceData.initVerify(publicKey);
        deviceData.update(bArr2);
        boolean zVerify = deviceData.verify(bArr);
        getSDKReferenceNumber = (getDeviceData + 67) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return zVerify;
    }
}
