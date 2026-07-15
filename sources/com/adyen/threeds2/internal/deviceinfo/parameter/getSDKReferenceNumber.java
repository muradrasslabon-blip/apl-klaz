package com.adyen.threeds2.internal.deviceinfo.parameter;

import android.app.Application;
import android.graphics.ImageFormat;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ExpandableListView;
import androidx.room.coroutines.f;
import atd.bb.completed;
import atd.e.ChallengeResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber implements AuthenticationRequestParameters {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char[] AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResultCancelled;
    private static long getDeviceData;
    private static long getSDKAppID;
    private static long getSDKTransactionID;
    private final Application getSDKReferenceNumber;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r6, byte r7, int r8) {
        /*
            int r6 = r6 + 97
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = r7 + 1
            byte[] r0 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$c
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r6
            r6 = r7
            r4 = r2
            goto L25
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r8]
        L25:
            int r6 = r6 + r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$g(int, byte, int):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        BuildConfig = 0;
        ChallengeResultCancelled = 1;
        getSDKAppID();
        AuthenticationRequestParameters = new char[]{62575, 5624, 14170, 20660, 29185, 37791, 48634, 57096, 63661, 6713, 15248, 17906, 26443, 32984, 41514, 50120, 60926, 3963, 10384, 18966, 27535, 29973, 38773, 45255, 53801, 62387, 7475, 16231, 22720, 31319, 39865, 42243, 51068, 26009, 33795, 42682, 49510, 58367, 613, 11269, 20151, 26969, 35779, 43591, 54296, 63160, 4393, 62575, 5624, 14170, 20660, 29185, 37791, 48634, 57096, 63663, 6694, 15246, 17832, 26479, 32966, 41518, 50058, 60903, 3957, 10463, 18994, 27527, 29977, 38768, 45302, 53807, 62389, 7445, 16231, 22729, 31315, 39827, 42247, 51040, 57591, 601, 9123, 19740, 41000, 16827, 25348, 1259, 9740, 51158, 59827, 35588, 44261, 20020, 28608, 4527, 13060, 54422, 63095, 38857, 47542, 23412, 31935, 7791, 16342, 8530, 49981, 58510, 62564, 5623, 14152, 20647, 29248, 37786, 48639, 57160, 63657, 6776, 15244, 17891, 26440, 32986, 41531, 50053, 60922, 3896, 10483, 18985, 27530, 29983, 38776, 45263, 53803, 62372, 62567, 5605, 14192, 20647, 29210, 37791, 48616, 57155};
        getDeviceData = -8512339040438053482L;
        getSDKAppID = 670348383477841367L;
    }

    public getSDKReferenceNumber(Application application) {
        application.getClass();
        this.getSDKReferenceNumber = application;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r33, char r34, int r35, java.lang.Object[] r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.a(int, char, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = 122 - r6
            int r0 = 19 - r8
            byte[] r1 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$a
            int r7 = 24 - r7
            byte[] r0 = new byte[r0]
            int r8 = 18 - r8
            r2 = 0
            if (r1 != 0) goto L13
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2b
        L13:
            r3 = r2
        L14:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r3
            r3 = r5
        L2b:
            int r7 = -r7
            int r6 = r6 + r7
            int r6 = r6 + (-11)
            r7 = r1
            r1 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.b(int, short, short, java.lang.Object[]):void");
    }

    private static void c(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $11 = ($10 + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        completed completedVar = new completed();
        char[] sDKTransactionID = completed.getSDKTransactionID(getSDKAppID ^ 2436480605514729170L, charArray, i);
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
                Object[] objArr2 = {Long.valueOf(sDKTransactionID[i2] ^ sDKTransactionID[i2 % 4]), Long.valueOf(i3), Long.valueOf(getSDKAppID)};
                Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(2011691457);
                if (sDKTransactionID2 == null) {
                    int mode = 2774 - View.MeasureSpec.getMode(0);
                    char offsetBefore = (char) (TextUtils.getOffsetBefore("", 0) + 13060);
                    int i4 = 25 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
                    String str$$g = $$g(23, (byte) 0, -1);
                    Class cls = Long.TYPE;
                    sDKTransactionID2 = ChallengeResult.getDeviceData(mode, offsetBefore, i4, -1416626223, false, str$$g, new Class[]{cls, cls, cls});
                }
                sDKTransactionID[i2] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {completedVar, completedVar};
                Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(-721583866);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = ChallengeResult.getDeviceData(408 - TextUtils.getOffsetAfter("", 0), (char) KeyEvent.getDeadChar(0, 0), 29 - ExpandableListView.getPackedPositionChild(0L), 144017174, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr3);
                $11 = ($10 + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = 26 - r6
            int r8 = 64 - r8
            byte[] r0 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$d
            int r7 = r7 * 6
            int r7 = r7 + 97
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r5 = r2
            r7 = r6
            goto L25
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            r3 = r0[r8]
        L25:
            int r8 = r8 + 1
            int r7 = r7 + r3
            int r7 = r7 + (-5)
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.d(short, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(java.lang.String r22, int r23, java.lang.Object[] r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.e(java.lang.String, int, java.lang.Object[]):void");
    }

    private static void getSDKTransactionID() throws Throwable {
        BuildConfig = (ChallengeResultCancelled + 77) % UserVerificationMethods.USER_VERIFY_PATTERN;
        byte[] bArr = $$d;
        byte b = bArr[20];
        byte b2 = b;
        Object[] objArr = new Object[1];
        d(b, b2, (byte) (b2 | 25), objArr);
        f.w(null, (String) objArr[0], "AuthenticationRequestParameters");
        ChallengeResultCancelled = (BuildConfig + 77) % UserVerificationMethods.USER_VERIFY_PATTERN;
        try {
            byte b3 = bArr[20];
            byte b4 = b3;
            Object[] objArr2 = new Object[1];
            d(b3, b4, (byte) (b4 | 25), objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            byte b5 = (byte) (bArr[26] + 1);
            Object[] objArr3 = new Object[1];
            d(b5, (byte) (b5 & 1), bArr[20], objArr3);
            Method method = cls.getMethod((String) objArr3[0], null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            Object[] objArr4 = {atd.as.AuthenticationRequestParameters.class.getField("getSDKAppID").get(null)};
            Object[] objArr5 = new Object[1];
            c("侻俚鴄♥鋩\ue487Ὲ", -ImageFormat.getBitsPerPixel(0), objArr5);
            Method method2 = Set.class.getMethod(((String) objArr5[0]).intern(), Object.class);
            method2.setAccessible(true);
            int i = ChallengeResultCancelled + 17;
            BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                int i2 = 84 / 0;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public static void init$0() {
        $$a = new byte[]{39, 64, -52, -10, -9, -26, 22, 4, -18, -20, -41, 6, -24, -16, 7, -13, -28, 0, -17, -10, 26, -6, 32, -34, 41, 0, -18, -19};
        $$b = 2;
    }

    public static void init$1() {
        $$d = new byte[]{39, 8, -31, -31, 24, -11, -49, 56, 6, -47, 62, 3, 20, -28, -10, 12, -5, 52, 5, -34, 0, 3, 20, -28, -10, 12, 14, 35, -12, 18, 10, -13, 7, 22, -6, 11, 4, -32, 0, 24, -11, -49, 56, 22, -63, 62, 3, 20, -28, -10, 12, 14, 35, -12, 18, 10, -13, 7, 22, -6, 11, 4, -32, 0, 3, 20, -28, -10, 12, -5, 52, 5, -34, 0};
        $$e = 112;
    }

    public static void init$2() {
        $$c = new byte[]{63, -107, 81, -105};
        $$f = 214;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x074e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x074f, code lost:
    
        r1 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0753, code lost:
    
        if (r1 != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0755, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0756, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0332, code lost:
    
        r2 = atd.e.ChallengeResult.getSDKTransactionID(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0336, code lost:
    
        if (r2 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0338, code lost:
    
        r2 = 2774 - (android.view.ViewConfiguration.getFadingEdgeLength() >> 16);
        r3 = (char) ((android.view.ViewConfiguration.getLongPressTimeout() >> 16) + 13060);
        r37 = (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 26;
        r5 = (byte) (-com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$a[r30]);
        r7 = new java.lang.Object[1];
        b(r5, (byte) (r5 + 2), r4[17], r7);
        r2 = atd.e.ChallengeResult.getDeviceData(r2, r3, r37, 1289043809, false, (java.lang.String) r7[0], null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x037a, code lost:
    
        ((java.lang.reflect.Field) r2).set(null, r12);
        r2 = atd.e.ChallengeResult.getSDKTransactionID(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0384, code lost:
    
        if (r2 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0386, code lost:
    
        r2 = 2774 - (android.util.TypedValue.complexToFraction(0, com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_RED, com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_RED) > com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.util.TypedValue.complexToFraction(0, com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_RED, com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_RED) == com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1));
        r3 = (char) (13060 - (android.view.ViewConfiguration.getWindowTouchSlop() >> 8));
        r37 = android.graphics.ImageFormat.getBitsPerPixel(0) + 26;
        r5 = (byte) (-com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$a[r30]);
        r7 = new java.lang.Object[1];
        b(r5, (byte) (r5 + 2), r4[17], r7);
        r2 = atd.e.ChallengeResult.getDeviceData(r2, r3, r37, 1289043809, false, (java.lang.String) r7[0], null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x03cf, code lost:
    
        r3 = new java.lang.Object[]{0L, ((java.lang.reflect.Field) r2).get(null)};
        r2 = atd.e.ChallengeResult.getSDKTransactionID(1314787788);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x03e2, code lost:
    
        if (r2 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x03e4, code lost:
    
        r2 = 2774 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16);
        r4 = (char) (13060 - android.text.TextUtils.indexOf("", ""));
        r37 = 25 - ((android.os.Process.getThreadPriority(0) + 20) >> 6);
        r5 = com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.$$a;
        r6 = r5[17];
        r12 = new java.lang.Object[1];
        b(r6, (byte) (r6 + 3), (byte) (-r5[13]), r12);
        r2 = atd.e.ChallengeResult.getDeviceData(r2, r4, r37, -1841948708, false, (java.lang.String) r12[0], new java.lang.Class[]{r10, java.lang.reflect.Method.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x042b, code lost:
    
        ((java.lang.Long) ((java.lang.reflect.Method) r2).invoke(null, r3)).getClass();
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0626  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean getSDKAppID(java.lang.String r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1879
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.getSDKReferenceNumber.getSDKAppID(java.lang.String):boolean");
    }

    public static void getSDKAppID() {
        getSDKTransactionID = -670681294497532876L;
    }
}
