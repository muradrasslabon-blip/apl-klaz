package atd.z;

import android.app.Application;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ExpandableListView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class CompletionEvent implements completed {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static int getDeviceData;
    private static long getSDKAppID;
    private static int getSDKReferenceNumber;
    private final Application getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, byte r7, byte r8) {
        /*
            byte[] r0 = atd.z.CompletionEvent.$$a
            int r6 = 119 - r6
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r8 = r8 * 4
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L17
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.CompletionEvent.$$c(short, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getDeviceData = 0;
        ChallengeResultCancelled = 1;
        getSDKAppID = 7106036580717836300L;
        getSDKReferenceNumber = -2038612665;
        AuthenticationRequestParameters = (char) 15687;
    }

    public CompletionEvent(Application application) {
        application.getClass();
        this.getSDKTransactionID = application;
    }

    private static void a(String str, String str2, String str3, int i, char c, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2;
        char c2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        Object obj = null;
        int i3 = 2;
        if (str2 != null) {
            int i4 = $11 + 49;
            $10 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i4 % 2 != 0) {
                str2.toCharArray();
                throw null;
            }
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            $11 = ($10 + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        atd.bb.onCompletion oncompletion = new atd.bb.onCompletion();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        oncompletion.getDeviceData = 0;
        while (oncompletion.getDeviceData < length3) {
            $10 = ($11 + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 2069;
                    char trimmedLength = (char) (TextUtils.getTrimmedLength("") + 44657);
                    int i5 = 32 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                    byte b = (byte) ($$b & 11);
                    byte b2 = (byte) (b - 2);
                    i2 = i3;
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(offsetBefore, trimmedLength, i5, -397560981, false, $$c(b, b2, b2), new Class[]{Object.class});
                } else {
                    i2 = i3;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(3095 - View.MeasureSpec.getMode(0), (char) (14366 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 18 - View.combineMeasuredStates(0, 0), -1211924053, false, $$c((short) 1, (byte) 0, (byte) 0), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(obj, objArr3)).intValue();
                int i6 = cArr3[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i6);
                objArr4[0] = oncompletion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    c2 = 1;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(1428 - TextUtils.getOffsetBefore("", 0), (char) Gravity.getAbsoluteGravity(0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 31, -1183253656, false, $$c((short) 0, (byte) 0, (byte) 0), new Class[]{Object.class, cls, cls});
                } else {
                    c2 = 1;
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                int i7 = cArr3[iIntValue2] * 32718;
                int i8 = i2;
                Object[] objArr5 = new Object[i8];
                objArr5[c2] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i7);
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2774 - (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) (View.resolveSizeAndState(0, 0, 0) + 13060), 25 - KeyEvent.getDeadChar(0, 0), -320602145, false, $$c((short) 51, (byte) 0, (byte) 0), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i9 = oncompletion.getDeviceData;
                cArr5[i9] = (char) (((((long) (r1 ^ charArray3[i9])) ^ (getSDKAppID ^ 1905653906042338631L)) ^ ((long) ((int) (((long) getSDKReferenceNumber) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) AuthenticationRequestParameters) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i9 + 1;
                obj = null;
                i3 = i8;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    public static void init$0() {
        $$a = new byte[]{47, -17, 30, 95};
        $$b = 150;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0096, code lost:
    
        if (r11 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x009d, code lost:
    
        if (r11 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009f, code lost:
    
        r0 = atd.z.CompletionEvent.ChallengeResultCancelled + 47;
        atd.z.CompletionEvent.getDeviceData = r0 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        if ((r0 % 2) == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        r0 = 74 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        return r11.getPasspointProviderFriendlyName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b7, code lost:
    
        return r11.getPasspointProviderFriendlyName();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006b A[PHI: r11
      0x006b: PHI (r11v3 java.lang.Object) = (r11v2 java.lang.Object), (r11v13 java.lang.Object) binds: [B:8:0x0069, B:5:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // atd.z.completed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String AuthenticationRequestParameters() throws java.lang.Throwable {
        /*
            r11 = this;
            int r0 = atd.z.CompletionEvent.getDeviceData
            int r0 = r0 + 113
            int r1 = r0 % 128
            atd.z.CompletionEvent.ChallengeResultCancelled = r1
            int r0 = r0 % 2
            android.app.Application r11 = r11.getSDKTransactionID
            r1 = 0
            r2 = 1
            r3 = 47286(0xb8b6, float:6.6262E-41)
            r4 = 0
            if (r0 != 0) goto L41
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r8 = r0 + 52
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r5 = 1073741824(0x40000000, float:2.0)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r0 = r3 << r0
            char r9 = (char) r0
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r5 = "Ջ泣袿磯"
            java.lang.String r6 = "ꍫ䨕땶ី"
            java.lang.String r7 = "ⁱ㶛\uf259殳"
            a(r5, r6, r7, r8, r9, r10)
            r0 = r10[r4]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object r11 = r11.getSystemService(r0)
            boolean r0 = r11 instanceof android.net.wifi.WifiManager
            if (r0 == 0) goto L80
            goto L6b
        L41:
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r8 = r0 >> 16
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r5 = 0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r3 = r3 - r0
            char r9 = (char) r3
            java.lang.Object[] r10 = new java.lang.Object[r2]
            java.lang.String r5 = "Ջ泣袿磯"
            java.lang.String r6 = "ꍫ䨕땶ី"
            java.lang.String r7 = "ⁱ㶛\uf259殳"
            a(r5, r6, r7, r8, r9, r10)
            r0 = r10[r4]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object r11 = r11.getSystemService(r0)
            boolean r0 = r11 instanceof android.net.wifi.WifiManager
            if (r0 == 0) goto L80
        L6b:
            int r0 = atd.z.CompletionEvent.ChallengeResultCancelled
            int r0 = r0 + 107
            int r2 = r0 % 128
            atd.z.CompletionEvent.getDeviceData = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L7d
            android.net.wifi.WifiManager r11 = (android.net.wifi.WifiManager) r11
            r0 = 64
            int r0 = r0 / r4
            goto L81
        L7d:
            android.net.wifi.WifiManager r11 = (android.net.wifi.WifiManager) r11
            goto L81
        L80:
            r11 = r1
        L81:
            if (r11 == 0) goto Lb8
            int r0 = atd.z.CompletionEvent.getDeviceData
            int r0 = r0 + 43
            int r2 = r0 % 128
            atd.z.CompletionEvent.ChallengeResultCancelled = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L99
            android.net.wifi.WifiInfo r11 = r11.getConnectionInfo()
            r0 = 71
            int r0 = r0 / r4
            if (r11 == 0) goto Lb8
            goto L9f
        L99:
            android.net.wifi.WifiInfo r11 = r11.getConnectionInfo()
            if (r11 == 0) goto Lb8
        L9f:
            int r0 = atd.z.CompletionEvent.ChallengeResultCancelled
            int r0 = r0 + 47
            int r1 = r0 % 128
            atd.z.CompletionEvent.getDeviceData = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lb3
            java.lang.String r11 = r11.getPasspointProviderFriendlyName()
            r0 = 74
            int r0 = r0 / r4
            return r11
        Lb3:
            java.lang.String r11 = r11.getPasspointProviderFriendlyName()
            return r11
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.CompletionEvent.AuthenticationRequestParameters():java.lang.String");
    }
}
