package atd.bc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.camera.camera2.adapter.b0;
import androidx.room.coroutines.f;
import atd.bb.completed;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.security.InvalidParameterException;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKEphemeralPublicKey {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] AuthenticationRequestParameters;
    private static int BuildConfig;
    private static long getDeviceData;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static boolean getSDKReferenceNumber;
    private static int getSDKTransactionID;

    private static String $$c(int i, byte b, int i2) {
        int i3 = 3 - (i * 3);
        int i4 = b + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
        int i5 = i2 * 3;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i5 + 1];
        int i6 = -1;
        if (bArr == null) {
            i4 = (-i3) + i5;
            i3 = i3;
            bArr = bArr;
            i6 = -1;
        }
        while (true) {
            int i7 = i6 + 1;
            bArr2[i7] = (byte) i4;
            int i8 = i3 + 1;
            if (i7 == i5) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i4 = (-bArr[i8]) + i4;
            i3 = i8;
            bArr = bArr3;
            i6 = i7;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        BuildConfig = 1;
        AuthenticationRequestParameters = new char[]{21713, 21700, 21708, 21707, 21701, 21754, 21638, 21711, 21749, 21744, 21755, 21746, 21720, 21703, 21745, 21723, 21679, 21674, 21706, 21747, 21710, 21752, 21758, 21680, 21748, 21759, 21691, 21686, 21726, 21718, 21750, 21669, 21712, 21667, 21671, 21705, 21682, 21717, 21709, 21715, 21704, 21695};
        getSDKTransactionID = 1286296678;
        getSDKAppID = true;
        getSDKReferenceNumber = true;
        getDeviceData = 8090579305036436336L;
    }

    public static void AuthenticationRequestParameters(String str, atd.aa.getDeviceData getdevicedata) throws Throwable {
        BuildConfig = (getSDKEphemeralPublicKey + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKAppID(str, getdevicedata);
        try {
            if (UUID.fromString(str).toString().equalsIgnoreCase(str)) {
                getSDKEphemeralPublicKey = (BuildConfig + 15) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return;
            }
            Object[] objArr = new Object[1];
            a(126 - Process.getGidForName(""), null, null, "\u0095\u0085\u0086\u008e\u0094\u0087\u0086\u008f\u008a\u0087\u008f\u0093\u0087\u0092\u0091\u0090\u0090\u0087\u0093\u008a\u008e\u0087\u0084\u008b\u008c\u008e\u008d", objArr);
            new InvalidParameterException(((String) objArr[0]).intern());
            throw getdevicedata.getSDKTransactionID();
        } catch (IllegalArgumentException unused) {
            Object[] objArr2 = new Object[1];
            a(TextUtils.getOffsetAfter("", 0) + 127, null, null, "\u0092\u0091\u0090\u0090\u0087\u008e\u0087\u0086\u008f\u008a\u0087\u0084\u008b\u008c\u008e\u008d", objArr2);
            new InvalidParameterException(((String) objArr2[0]).intern());
            throw getdevicedata.getSDKTransactionID();
        }
    }

    private static void a(int i, String str, int[] iArr, String str2, Object[] objArr) throws Throwable {
        float f;
        char c;
        String str3 = str2;
        int i2 = 2;
        Object bytes = str3;
        if (str3 != null) {
            int i3 = $10 + 119;
            $11 = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i3 % 2 == 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr = AuthenticationRequestParameters;
        Class cls = Integer.TYPE;
        char c2 = '0';
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i4])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        c = c2;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2554 - MotionEvent.axisFromString(""), (char) (48597 - TextUtils.indexOf("", c2, 0, 0)), Color.rgb(0, 0, 0) + 16777247, -390605202, false, $$c(0, (byte) 0, 0), new Class[]{cls});
                    } else {
                        c = c2;
                    }
                    cArr2[i4] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i4++;
                    c2 = c;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char c3 = c2;
        Object[] objArr3 = {Integer.valueOf(getSDKTransactionID)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(AndroidCharacter.getMirror(c3) + 'c', (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 32, 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        boolean z = getSDKReferenceNumber;
        float f2 = BitmapDescriptorFactory.HUE_RED;
        if (z) {
            int i5 = $11 + 41;
            $10 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i6 = i5 % 2;
            int length2 = bArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length2;
            char[] cArr3 = new char[length2];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i7 = challengeResultTimeout.getSDKAppID;
                int i8 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i7 >= i8) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                int i9 = $11 + 117;
                $10 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i9 % 2 != 0) {
                    cArr3[i7] = (char) (cArr[bArr[(i8 % 1) % i7] - i] + iIntValue);
                    Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID3 == null) {
                        int i10 = 1698 - (ViewConfiguration.getScrollFriction() > f2 ? 1 : (ViewConfiguration.getScrollFriction() == f2 ? 0 : -1));
                        char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 29;
                        byte length3 = (byte) $$a.length;
                        f = f2;
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(i10, maximumDrawingCacheSize, maximumDrawingCacheSize2, -1620360563, false, $$c(0, length3, (byte) (length3 - 4)), new Class[]{Object.class, Object.class});
                    } else {
                        f = f2;
                    }
                    ((Method) sDKTransactionID3).invoke(null, objArr4);
                } else {
                    f = f2;
                    cArr3[i7] = (char) (cArr[bArr[(i8 - 1) - i7] + i] - iIntValue);
                    Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID4 == null) {
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 1697;
                        char c4 = (char) (1 - (ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1)));
                        int bitsPerPixel = 28 - ImageFormat.getBitsPerPixel(0);
                        byte length4 = (byte) $$a.length;
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(edgeSlop, c4, bitsPerPixel, -1620360563, false, $$c(0, length4, (byte) (length4 - 4)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID4).invoke(null, objArr5);
                }
                f2 = f;
            }
        } else if (getSDKAppID) {
            int length5 = charArray.length;
            challengeResultTimeout.AuthenticationRequestParameters = length5;
            char[] cArr4 = new char[length5];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i11 = challengeResultTimeout.getSDKAppID;
                int i12 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr4);
                    return;
                }
                cArr4[i11] = (char) (cArr[charArray[(i12 - 1) - i11] - i] - iIntValue);
                Object[] objArr6 = new Object[i2];
                objArr6[1] = challengeResultTimeout;
                objArr6[0] = challengeResultTimeout;
                Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID5 == null) {
                    int i13 = (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 1697;
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                    int iLastIndexOf = 28 - TextUtils.lastIndexOf("", c3, 0, 0);
                    byte length6 = (byte) $$a.length;
                    sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(i13, cAxisFromString, iLastIndexOf, -1620360563, false, $$c(0, length6, (byte) (length6 - 4)), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID5).invoke(null, objArr6);
                c3 = '0';
                i2 = 2;
            }
        } else {
            int length7 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length7;
            char[] cArr5 = new char[length7];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i14 = challengeResultTimeout.getSDKAppID;
                int i15 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i14 >= i15) {
                    objArr[0] = new String(cArr5);
                    return;
                } else {
                    cArr5[i14] = (char) (cArr[iArr[(i15 - 1) - i14] - i] - iIntValue);
                    challengeResultTimeout.getSDKAppID = i14 + 1;
                }
            }
        }
    }

    private static void b(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 97) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
            $11 = ($10 + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
        } else {
            charArray = str;
        }
        completed completedVar = new completed();
        char[] sDKTransactionID = completed.getSDKTransactionID(getDeviceData ^ 2436480605514729170L, charArray, i);
        completedVar.getSDKTransactionID = 4;
        while (true) {
            int i2 = completedVar.getSDKTransactionID;
            if (i2 >= sDKTransactionID.length) {
                objArr[0] = new String(sDKTransactionID, 4, sDKTransactionID.length - 4);
                return;
            }
            int i3 = i2 - 4;
            completedVar.getSDKAppID = i3;
            try {
                Object[] objArr2 = {Long.valueOf(sDKTransactionID[i2] ^ sDKTransactionID[i2 % 4]), Long.valueOf(i3), Long.valueOf(getDeviceData)};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(2011691457);
                if (sDKTransactionID2 == null) {
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 2774;
                    char cResolveSize = (char) (View.resolveSize(0, 0) + 13060);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 25;
                    String str$$c = $$c(0, (byte) 9, 0);
                    Class cls = Long.TYPE;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(scrollBarFadeDuration, cResolveSize, scrollBarSize, -1416626223, false, str$$c, new Class[]{cls, cls, cls});
                }
                sDKTransactionID[i2] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {completedVar, completedVar};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-721583866);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(409 - (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 30 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 144017174, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    public static void getSDKAppID(Object obj, atd.aa.getDeviceData getdevicedata) throws Throwable {
        int i = getSDKEphemeralPublicKey;
        int i2 = i + 121;
        BuildConfig = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (obj == null) {
            Object[] objArr = new Object[1];
            a(AndroidCharacter.getMirror('0') + 'O', null, null, "\u008c\u008c\u008b\u008a\u0087\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", objArr);
            new InvalidParameterException(((String) objArr[0]).intern());
            throw getdevicedata.getSDKTransactionID();
        }
        int i3 = i + 79;
        BuildConfig = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int[], java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v14 */
    public static Object[] getSDKReferenceNumber(Context context, int i, int i2) {
        char c;
        ?? r10 = 0;
        int i3 = 1;
        int i4 = 0;
        if (context == null) {
            Object[] objArr = {new int[]{i}, new int[1], new int[]{i}, null};
            int iMyTid = Process.myTid();
            int iK = b0.k((~((~iMyTid) | 145434270)) | 2171926, 420, ((~(iMyTid | 145434270)) * 420) + 223169464, i2);
            int i5 = iK ^ (iK << 13);
            int i6 = i5 ^ (i5 >>> 17);
            ((int[]) objArr[1])[0] = i6 ^ (i6 << 5);
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            a(127 - Color.blue(0), null, null, "\u008c\u008e\u009f\u0088\u0085\u008a\u0088\u0099\u009e\u009c\u009c\u009b\u009d\u0098\u009c\u009c\u009b\u0097\u0098\u0095\u0086\u008b\u008e\u0098\u009a\u0086\u0088\u0099\u008b\u0085\u0084\u0089\u0098\u0097\u008e\u0096\u008e\u0083", objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
            c = 3;
            try {
                Object[] objArr4 = new Object[1];
                a(127 - View.getDefaultSize(0, 0), null, null, "¦\u0090¢ ¥\u0093\u0088\u008f\u0099\u0093\u008a£¢\u0081¥¤\u008b\u0082\u0084\u0092\u0087\u0093\u0088\u008f\u0099\u0093\u008a£¢¡ ", objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    a(127 - (ViewConfiguration.getWindowTouchSlop() >> 8), null, null, "\u008c\u008e\u009f\u0088\u0085\u008a\u0088\u0099\u009e\u009c\u009c\u009b\u009d\u0098\u009c\u009c\u009b\u0097\u0098\u0095\u0086\u008b\u008e\u0098\u009a\u0086\u0088\u0099\u008b\u0085\u0084\u0089\u0098\u0097\u008e\u0096\u008e\u0083", objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    b("曳暰㍨뷘ဟ曷ᛉႪし鼍방䜰쮍ㆾ\ue5fe붆攂樶ጨᐢ㲝鲗룽䭷혿㕐\ue65bꇸ憧澚\u0fe8ᡬ㬩聇땃", TextUtils.lastIndexOf("", '0', 0, 0) + 1, objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        a(Color.argb(0, 0, 0, 0) + 127, null, null, "\u008c\u008e\u009f\u0088\u0085\u008a\u0088\u0099\u009e\u009c\u009c\u009b\u009d\u0098\u009c\u009c\u009b\u0097\u0098\u0095\u0086\u008b\u008e\u0098\u009a\u0086\u0088\u0099\u008b\u0085\u0084\u0089\u0098\u0097\u008e\u0096\u008e\u0083", objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            b("ꝼꜝ\uec23㫫ᤋ맯釋ᦟ\uf19b䁠㭃之ਏ\ueefe拑뒉ꒁ땷鑃ᵛﴟ䎎㿡䉹ឱ\uea11慳", (-1) - TextUtils.indexOf((CharSequence) "", '0', 0), objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            a(View.getDefaultSize(0, 0) + 127, null, null, "\u0099\u0084¤\u008e\u008a\u008e¨\u0084¤\u008e§\u0085\u008e\u009e\u0086\u0084¤", objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                b("ꝼꜝ\uec23㫫ᤋ맯釋ᦟ\uf19b䁠㭃之ਏ\ueefe拑뒉ꒁ땷鑃ᵛﴟ䎎㿡䉹ឱ\uea11慳", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1, objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                b("\u173e\u1759靆䬦ꁣ슁\ue016ꃕ䇗㬏䪁\uf76c멉閑ጼ෴ᓋ츙", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1, objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    b("騁驠ꢖ棤\uea76ﵚ쏄\ueae2쳦ӕ楌봶㝲ꩋマ䟴駼\uf1c2왌\uee26쁑ܹ涮넠⫈꺿㍣宙鵖\uf421\udadd\ue201쟗ᮭ恿뒍⸳", ExpandableListView.getPackedPositionGroup(0L), objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    b("ㆊ\u31ed仾癰讑ᬹ\udd40謧杣\ue2b7矗\udc9e鳽䰩\u2e6d☉㉴ឫ", ExpandableListView.getPackedPositionType(0L), objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    int i7 = 16;
                                    Object[] objArr17 = new Object[1];
                                    a(127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), null, null, "\u008f©\u008a\u0091\u0084¤\u008e§\u0085\u008e\u009e\u0098\u0094\u009f\u0098\u0086\u008a\u0084\u0086\u008a\u008f\u0085\u0098\u0093\u0088\u008f\u0099\u0093\u008a\u008e", objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    b("\ud826\ud855ꁷ퐖㛭\uf5bc缵㙥軏\u0c29햯懱畓ꊶ", Color.red(0), objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i8 = 0;
                                    while (i8 < length) {
                                        Object obj = objArr19[i8];
                                        int i9 = i7;
                                        Object[] objArr20 = new Object[i3];
                                        a(View.MeasureSpec.getMode(i4) + 127, r10, r10, "ª\u009c\u009b\u0098\u009d", objArr20);
                                        try {
                                            Object[] objArr21 = {((String) objArr20[i4]).intern()};
                                            Object[] objArr22 = new Object[i3];
                                            b("굜괶퀭秹⨇藮틋⪀ﯺ籴硐紊9틭⇄螅꺽褹흆⸜\uf70e羛粳煂ᶑ형≡鯠ꨊ貖쯮≰\uf090挒煃瓸\u197f\ud9bb☒齓\ua7ed", ViewConfiguration.getTapTimeout() >> 16, objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i4]).intern());
                                            int i10 = i4;
                                            Object[] objArr23 = new Object[i3];
                                            b("壴墓\ue9a4궪밧뱣ښ번ฒ䗽값\ueb28\uf58a\ueb75\uf59b", ViewConfiguration.getWindowTouchSlop() >> 8, objArr23);
                                            Object objInvoke3 = cls5.getMethod(((String) objArr23[i10]).intern(), String.class).invoke(r10, objArr21);
                                            try {
                                                Object[] objArr24 = new Object[i3];
                                                a(126 - TextUtils.indexOf((CharSequence) "", '0'), r10, r10, "\u0084\u0099\u008b\u0086\u008e\u008a¤\u0088¦\u0098\u0094\u009f\u0098\u0086\u008a\u0084\u0086\u008a\u008f\u0085\u0098\u0093\u0088\u008f\u0099\u0093\u008a\u008e", objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[i10]).intern());
                                                Object[] objArr25 = new Object[i3];
                                                b("팁퍵鞭ﾅ\ud83b쉠咃\ud8a4藽㯢︈輧繣镾Ꞩ", View.combineMeasuredStates(i10, i10), objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[i10]).intern(), null).invoke(obj, null))};
                                                    Object[] objArr27 = new Object[i3];
                                                    b("굜괶퀭秹⨇藮틋⪀ﯺ籴硐紊9틭⇄螅꺽褹흆⸜\uf70e羛粳煂ᶑ형≡鯠ꨊ貖쯮≰\uf090挒煃瓸\u197f\ud9bb☒齓\ua7ed", View.MeasureSpec.makeMeasureSpec(0, 0), objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                    Object[] objArr28 = new Object[i3];
                                                    a(127 - (ViewConfiguration.getEdgeSlop() >> 16), null, null, "\u0084\u0086\u008e\u0085\u0088©\u0088\u0086\u0099\u0084 \u0084\u0086\u008e\u0099\u0084\u008a\u0084¤", objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    int i11 = 0;
                                                    while (i11 < 2) {
                                                        Object obj2 = objArr3[i11];
                                                        try {
                                                            Object[] objArr29 = new Object[i3];
                                                            b("\u0ef0ບ⤍씳礪糎渁禭塖蕔쒚⸧ꎕ⯍鴎풨\u0d11瀙殌紱咢蚻쁹≴빭⽷黦죧থ疭眳煕匮騾춬⟕뫄₊", TextUtils.indexOf((CharSequence) "", '0') + i3, objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                            Object[] objArr30 = new Object[i3];
                                                            a(126 - MotionEvent.axisFromString(""), null, null, "\u008c\u008e\u009f\u0088\u0085\u008a\u0088\u0099\u009e\u009c\u009c\u009b\u009d\u0086\u0085\u0084\u0083\u0082\u008b¦\u0086\u0084¤", objArr30);
                                                            if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {new int[]{i}, new int[1], new int[]{i ^ 1}, null};
                                                                int iMyUid = Process.myUid();
                                                                int i12 = ~iMyUid;
                                                                int iD = f.D((~(iMyUid | (-42357259))) | (~(312965663 | i12)) | (-401047360), 140, (((~((-130438955) | i12)) | 42357258) * (-280)) + (((iMyUid | (-130438955)) * 140) - 1083751696), i9, i2);
                                                                int i13 = iD ^ (iD << 13);
                                                                int i14 = i13 ^ (i13 >>> 17);
                                                                ((int[]) objArr31[1])[0] = i14 ^ (i14 << 5);
                                                                return objArr31;
                                                            }
                                                            i11++;
                                                            i3 = 1;
                                                        } catch (Throwable th) {
                                                            Throwable cause = th.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    i8++;
                                                    i7 = i9;
                                                    r10 = 0;
                                                    i3 = 1;
                                                    i4 = 0;
                                                } catch (Throwable th2) {
                                                    Throwable cause2 = th2.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                Throwable cause3 = th3.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            Throwable cause4 = th4.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    Throwable cause5 = th5.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                Throwable cause6 = th6.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th6;
                            }
                        } catch (Throwable th7) {
                            Throwable cause7 = th7.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        Throwable cause8 = th8.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th8;
                    }
                } catch (Throwable th9) {
                    Throwable cause9 = th9.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th9;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            c = 3;
        }
        Object[] objArr32 = new Object[4];
        objArr32[0] = new int[]{i};
        objArr32[1] = new int[1];
        objArr32[2] = new int[]{i};
        objArr32[c] = null;
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i15 = ~iUptimeMillis;
        int iK2 = b0.k(~(i15 | (-38978391)), 301, (((~(iUptimeMillis | (-221505100))) | 220275721 | (~((-37749013) | i15))) * (-301)) + (((~((-221505100) | i15)) | (-38978391)) * (-602)) + 440897165, i2);
        int i16 = iK2 ^ (iK2 << 13);
        int i17 = i16 ^ (i16 >>> 17);
        ((int[]) objArr32[1])[0] = i17 ^ (i17 << 5);
        return objArr32;
    }

    public static void init$0() {
        $$a = new byte[]{48, -109, -115, -11};
        $$b = 126;
    }

    public static void AuthenticationRequestParameters(int i, atd.aa.getDeviceData getdevicedata) {
        int i2 = (getSDKEphemeralPublicKey + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
        BuildConfig = i2;
        if (i < 5) {
            throw getdevicedata.getSDKAppID();
        }
        int i3 = i2 + 9;
        getSDKEphemeralPublicKey = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
