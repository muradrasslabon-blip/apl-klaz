package atd.b;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.material.c;
import atd.bb.ChallengeResultKt;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class getSDKReferenceNumber extends getDeviceData<String> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char getDeviceData;
    private static char[] getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, byte r7, int r8) {
        /*
            int r7 = r7 + 4
            int r6 = r6 + 65
            int r8 = r8 * 4
            int r0 = r8 + 1
            byte[] r1 = atd.b.getSDKReferenceNumber.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r1
            r4 = r2
            r1 = r7
            r7 = r8
            goto L2c
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L22:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.b.getSDKReferenceNumber.$$c(byte, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKReferenceNumber = 0;
        getSDKTransactionID = 1;
        getSDKAppID = new char[]{19807, 30881, 30898, 30888, 30885, 19800, 30887, 30900, 19806, 30851, 30850, 19805, 30894, 30883, 30911, 30890};
        getDeviceData = (char) 19800;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public getSDKReferenceNumber(String str) throws Throwable {
        Object[] objArr = new Object[1];
        a("\b\u0000\u0007\u000e\f\u000e\u0000\u0002\u000e\t\n\u0006\u0005\n\u0000\u0003\u0006\u000f", Color.argb(0, 0, 0, 0) + 18, (byte) (7 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), objArr);
        super(((String) objArr[0]).intern(), str);
    }

    private static void a(String str, int i, byte b, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        int i3;
        char c;
        char c2;
        byte b2;
        char c3 = 2;
        if (str != null) {
            int i4 = $10 + 35;
            $11 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i4 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        ChallengeResultKt challengeResultKt = new ChallengeResultKt();
        char[] cArr2 = getSDKAppID;
        Class cls = Integer.TYPE;
        float f = BitmapDescriptorFactory.HUE_RED;
        byte b3 = -1;
        int i5 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                char c4 = c3;
                int i7 = $10 + 123;
                $11 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i7 % 2 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-317146529);
                        if (sDKTransactionID == null) {
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(View.getDefaultSize(0, 0) + 2158, (char) (Process.myTid() >> 22), Color.red(0) + 36, 829471823, false, $$c((byte) 0, (byte) -1, 0), new Class[]{cls});
                        }
                        cArr3[i6] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr2[i6])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-317146529);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(Drawable.resolveOpacity(0, 0) + 2158, (char) (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 37 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 829471823, false, $$c((byte) 0, (byte) -1, 0), new Class[]{cls});
                    }
                    cArr3[i6] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                    i6++;
                }
                c3 = c4;
            }
            cArr2 = cArr3;
        }
        char c5 = c3;
        Object[] objArr4 = {Integer.valueOf(getDeviceData)};
        Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-317146529);
        char c6 = '0';
        int i8 = 1;
        if (sDKTransactionID3 == null) {
            sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2158 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), 37 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 829471823, false, $$c((byte) 0, (byte) -1, 0), new Class[]{cls});
        }
        char cCharValue = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            int i9 = $10 + 41;
            $11 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i9 % 2 == 0) {
                i2 = i + 76;
                cArr4[i2] = (char) (cArr[i2] << b);
            } else {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b);
            }
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            challengeResultKt.getSDKReferenceNumber = 0;
            while (true) {
                int i10 = challengeResultKt.getSDKReferenceNumber;
                if (i10 >= i2) {
                    break;
                }
                float f2 = f;
                char c7 = cArr[i10];
                challengeResultKt.getDeviceData = c7;
                int i11 = i8;
                char c8 = cArr[i10 + 1];
                challengeResultKt.getSDKAppID = c8;
                if (c7 == c8) {
                    cArr4[i10] = (char) (c7 - b);
                    cArr4[i10 + 1] = (char) (c8 - b);
                    b2 = b3;
                } else {
                    Object[] objArr5 = new Object[13];
                    objArr5[12] = challengeResultKt;
                    objArr5[11] = Integer.valueOf(cCharValue);
                    objArr5[10] = challengeResultKt;
                    objArr5[9] = challengeResultKt;
                    objArr5[8] = Integer.valueOf(cCharValue);
                    objArr5[7] = challengeResultKt;
                    objArr5[6] = challengeResultKt;
                    objArr5[5] = Integer.valueOf(cCharValue);
                    objArr5[4] = challengeResultKt;
                    objArr5[3] = challengeResultKt;
                    objArr5[c5] = Integer.valueOf(cCharValue);
                    objArr5[i11] = challengeResultKt;
                    objArr5[i5] = challengeResultKt;
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                    if (sDKTransactionID4 == null) {
                        c = '\n';
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1258;
                        c2 = '\t';
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", c6, i5) + 34415);
                        int windowTouchSlop = 41 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                        byte b4 = (byte) ($$b & 15);
                        i3 = i5;
                        byte b5 = (byte) (b4 - 3);
                        String str$$c = $$c(b4, b5, (byte) (b5 + 1));
                        Class cls2 = Integer.TYPE;
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(doubleTapTimeout, cLastIndexOf, windowTouchSlop, -307955329, false, str$$c, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                    } else {
                        i3 = i5;
                        c = '\n';
                        c2 = '\t';
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                    int i12 = challengeResultKt.ChallengeResultCancelled;
                    if (iIntValue == i12) {
                        Object[] objArr6 = new Object[11];
                        objArr6[c] = challengeResultKt;
                        objArr6[c2] = Integer.valueOf(cCharValue);
                        objArr6[8] = challengeResultKt;
                        objArr6[7] = Integer.valueOf(cCharValue);
                        objArr6[6] = Integer.valueOf(cCharValue);
                        objArr6[5] = challengeResultKt;
                        objArr6[4] = challengeResultKt;
                        objArr6[3] = Integer.valueOf(cCharValue);
                        objArr6[c5] = Integer.valueOf(cCharValue);
                        objArr6[i11] = challengeResultKt;
                        objArr6[i3] = challengeResultKt;
                        Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                        if (sDKTransactionID5 == null) {
                            int gidForName = Process.getGidForName("") + 2224;
                            char c9 = (char) ((TypedValue.complexToFloat(i3) > f2 ? 1 : (TypedValue.complexToFloat(i3) == f2 ? 0 : -1)) + 53070);
                            int iIndexOf = 20 - TextUtils.indexOf((CharSequence) "", '0');
                            b2 = -1;
                            String str$$c2 = $$c((byte) 57, (byte) -1, i3);
                            Class cls3 = Integer.TYPE;
                            sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(gidForName, c9, iIndexOf, 246098488, false, str$$c2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                        } else {
                            b2 = -1;
                        }
                        int iIntValue2 = ((Integer) ((Method) sDKTransactionID5).invoke(null, objArr6)).intValue();
                        int i13 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                        int i14 = challengeResultKt.getSDKReferenceNumber;
                        cArr4[i14] = cArr2[iIntValue2];
                        cArr4[i14 + 1] = cArr2[i13];
                    } else {
                        b2 = -1;
                        int i15 = challengeResultKt.AuthenticationRequestParameters;
                        int i16 = challengeResultKt.getSDKTransactionID;
                        int i17 = challengeResultKt.getMessageVersion;
                        if (i15 == i16) {
                            i8 = i11;
                            int iD = c.D(i17, cCharValue, i8, cCharValue);
                            challengeResultKt.getMessageVersion = iD;
                            int iD2 = c.D(i12, cCharValue, i8, cCharValue);
                            challengeResultKt.ChallengeResultCancelled = iD2;
                            int i18 = (i16 * cCharValue) + iD2;
                            int i19 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i19] = cArr2[(i15 * cCharValue) + iD];
                            cArr4[i19 + i8] = cArr2[i18];
                        } else {
                            i8 = i11;
                            int i20 = (i15 * cCharValue) + i12;
                            int i21 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i21] = cArr2[i20];
                            cArr4[i21 + i8] = cArr2[(i16 * cCharValue) + i17];
                        }
                        challengeResultKt.getSDKReferenceNumber += 2;
                        f = f2;
                        b3 = b2;
                        c6 = '0';
                        i5 = 0;
                    }
                }
                i8 = i11;
                challengeResultKt.getSDKReferenceNumber += 2;
                f = f2;
                b3 = b2;
                c6 = '0';
                i5 = 0;
            }
        }
        int i22 = 0;
        while (i22 < i) {
            int i23 = $10 + 11;
            $11 = i23 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i23 % 2 == 0) {
                cArr4[i22] = (char) (cArr4[i22] ^ 31443);
                i22 += 104;
            } else {
                cArr4[i22] = (char) (cArr4[i22] ^ 13722);
                i22++;
            }
        }
        objArr[0] = new String(cArr4);
    }

    private static boolean getSDKTransactionID(String str) {
        int i = getSDKReferenceNumber + 3;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            TextUtils.isEmpty(str);
            throw null;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        int i2 = getSDKReferenceNumber + 15;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            int i3 = 82 / 0;
        }
        return false;
    }

    public static void init$0() {
        $$a = new byte[]{40, 74, -99, -21};
        $$b = 162;
    }

    @Override // atd.b.getDeviceData
    public final /* synthetic */ boolean getSDKReferenceNumber(String str) {
        getSDKTransactionID = (getSDKReferenceNumber + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
        boolean sDKTransactionID = getSDKTransactionID(str);
        int i = getSDKReferenceNumber + 11;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 1 / 0;
        }
        return sDKTransactionID;
    }
}
