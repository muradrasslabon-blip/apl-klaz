package atd.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.compose.material.c;
import atd.bb.ChallengeResultKt;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long AuthenticationRequestParameters;
    private static int BuildConfig;
    private static char[] getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r7, byte r8, byte r9) {
        /*
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r9 = r9 + 4
            int r8 = r8 + 103
            byte[] r0 = atd.d.getSDKReferenceNumber.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r8 = r9
            r5 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            int r9 = r9 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L28:
            int r9 = r9 + r3
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.$$c(int, byte, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        BuildConfig = 1;
        getSDKReferenceNumber = 0;
        getSDKAppID = 1;
        getSDKAppID();
        ViewConfiguration.getMaximumFlingVelocity();
        Process.getGidForName("");
        TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        TextUtils.getCapsMode("", 0, 0);
        Process.myTid();
        TextUtils.indexOf("", "", 0, 0);
        TextUtils.indexOf((CharSequence) "", '0');
        ExpandableListView.getPackedPositionType(0L);
        Gravity.getAbsoluteGravity(0, 0);
        View.resolveSizeAndState(0, 0, 0);
        SystemClock.currentThreadTimeMillis();
        PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        ViewConfiguration.getMaximumFlingVelocity();
        SystemClock.elapsedRealtime();
        TextUtils.indexOf((CharSequence) "", '0', 0);
        BuildConfig = (getSDKTransactionID + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r27, char r28, int r29, java.lang.Object[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.a(int, char, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber getDeviceData(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.getDeviceData(java.util.Map):atd.d.getSDKReferenceNumber$getSDKReferenceNumber");
    }

    public static void getSDKAppID() {
        getDeviceData = new char[]{62541, 55478, 44494, 29439, 18231, 5203, 63856, 52674, 37602, 26616, 13336, 6486, 62517, 7851, 62573, 55473, 44481, 29433, 18209, 5208, 63856, 63901, 54632, 40977, 32572, 19184, 6555};
        AuthenticationRequestParameters = 429730515464280281L;
    }

    private static C0005getSDKReferenceNumber getSDKTransactionID(String... strArr) throws Throwable {
        Charset deviceData;
        getDeviceData getdevicedataAuthenticationRequestParameters;
        int i = getSDKReferenceNumber;
        int i2 = i + 115;
        getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            int length = strArr.length;
            throw null;
        }
        if (strArr.length > 0) {
            int i3 = i + 117;
            getSDKAppID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i3 % 2 != 0 ? (getdevicedataAuthenticationRequestParameters = getDeviceData.AuthenticationRequestParameters(strArr[0])) == null : (getdevicedataAuthenticationRequestParameters = getDeviceData.AuthenticationRequestParameters(strArr[0])) == null) {
                return null;
            }
            if (strArr.length > 1) {
                deviceData = getDeviceData(strArr[1]);
                getSDKAppID = (getSDKReferenceNumber + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } else {
                deviceData = null;
            }
        } else {
            deviceData = null;
            getdevicedataAuthenticationRequestParameters = null;
        }
        if (getdevicedataAuthenticationRequestParameters == null) {
            return null;
        }
        int i4 = getSDKReferenceNumber + 77;
        getSDKAppID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 != 0) {
            return getdevicedataAuthenticationRequestParameters.getSDKAppID(deviceData);
        }
        C0005getSDKReferenceNumber sDKAppID = getdevicedataAuthenticationRequestParameters.getSDKAppID(deviceData);
        int i5 = 68 / 0;
        return sDKAppID;
    }

    public static void init$0() {
        $$a = new byte[]{4, -95, 14, -12};
        $$b = 20;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ getDeviceData[] $VALUES;
        public static final getDeviceData APPLICATION_JOSE;
        public static final getDeviceData APPLICATION_JSON;
        private static char AuthenticationRequestParameters;
        private static int ChallengeResult;
        private static int getDeviceData;
        private static int getSDKAppID;
        private static char[] getSDKReferenceNumber;
        private static int getSDKTransactionID;
        private final String mValue;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(short r7, short r8, int r9) {
            /*
                int r9 = r9 + 65
                int r8 = r8 * 2
                int r8 = 4 - r8
                int r7 = r7 * 3
                int r7 = 1 - r7
                byte[] r0 = atd.d.getSDKReferenceNumber.getDeviceData.$$a
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r9
                r4 = r2
                r9 = r8
                goto L28
            L15:
                r3 = r2
            L16:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r6
            L28:
                int r3 = -r3
                int r8 = r8 + r3
                int r9 = r9 + 1
                r3 = r9
                r9 = r8
                r8 = r3
                r3 = r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.getDeviceData.$$c(short, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            getSDKAppID = 0;
            ChallengeResult = 1;
            getDeviceData = 0;
            getSDKTransactionID = 1;
            getSDKTransactionID();
            Object[] objArr = new Object[1];
            a("\f\u0005\b\u0011\f\n\r\u0000\u000e\u0001\u0014\u0010\u0012\u0015\u0001\u0018", 16 - Color.alpha(0), (byte) (View.resolveSizeAndState(0, 0, 0) + 42), objArr);
            String strIntern = ((String) objArr[0]).intern();
            Object[] objArr2 = new Object[1];
            a("\u0003\f\n\u0017\n\u0007\u0003\u0002\u0011\u0002\u0007\u0013\u000f\u0004\u0018\u0007", ExpandableListView.getPackedPositionChild(0L) + 17, (byte) (48 - (ViewConfiguration.getEdgeSlop() >> 16)), objArr2);
            APPLICATION_JSON = new getDeviceData(strIntern, 0, ((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            a("\f\u0005\b\u0011\f\n\r\u0000\u000e\u0001\u0014\u0010\u0013\u0001\u0003\r", (Process.myTid() >> 22) + 16, (byte) (21 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), objArr3);
            String strIntern2 = ((String) objArr3[0]).intern();
            Object[] objArr4 = new Object[1];
            a("\u0003\f\n\u0017\n\u0007\u0003\u0002\u0011\u0002\u0007\u0013\u0011\u0018\u0001\u0005", 17 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (byte) (11 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), objArr4);
            APPLICATION_JOSE = new getDeviceData(strIntern2, 1, ((String) objArr4[0]).intern());
            $VALUES = getSDKAppID();
            ChallengeResult = (getSDKAppID + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
        }

        private getDeviceData(String str, int i, String str2) {
            this.mValue = str2;
        }

        public static getDeviceData AuthenticationRequestParameters(String str) throws CloneNotSupportedException {
            getDeviceData[] getdevicedataArrValues = values();
            int length = getdevicedataArrValues.length;
            getSDKTransactionID = (getDeviceData + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
            for (int i = 0; i < length; i++) {
                int i2 = getDeviceData + 1;
                getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    getDeviceData getdevicedata = getdevicedataArrValues[i];
                    int i3 = 46 / 0;
                    if (getdevicedata.mValue.equalsIgnoreCase(str)) {
                        return getdevicedata;
                    }
                } else {
                    getDeviceData getdevicedata2 = getdevicedataArrValues[i];
                    if (getdevicedata2.mValue.equalsIgnoreCase(str)) {
                        return getdevicedata2;
                    }
                }
            }
            return null;
        }

        private static void a(String str, int i, byte b, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            char c;
            char c2;
            int length;
            char[] cArr;
            int i3;
            int i4;
            char c3;
            if (str != null) {
                $10 = ($11 + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            ChallengeResultKt challengeResultKt = new ChallengeResultKt();
            char[] cArr3 = getSDKReferenceNumber;
            Class cls = Integer.TYPE;
            int i5 = -317146529;
            char c4 = '\b';
            if (cArr3 != null) {
                int i6 = $10 + 97;
                $11 = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i6 % 2 == 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                    i3 = 1;
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                    i3 = 0;
                }
                while (i3 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i3])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i5);
                        if (sDKTransactionID == null) {
                            i4 = i5;
                            c3 = c4;
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getScrollBarSize() >> 8) + 2158, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 36, 829471823, false, $$c((short) 0, (short) 0, 0), new Class[]{cls});
                        } else {
                            i4 = i5;
                            c3 = c4;
                        }
                        cArr[i3] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        i3++;
                        i5 = i4;
                        c4 = c3;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr3 = cArr;
            }
            int i7 = i5;
            char c5 = c4;
            Object[] objArr3 = {Integer.valueOf(AuthenticationRequestParameters)};
            Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i7);
            if (sDKTransactionID2 == null) {
                sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2158 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 36 - (ViewConfiguration.getFadingEdgeLength() >> 16), 829471823, false, $$c((short) 0, (short) 0, 0), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            if (i % 2 != 0) {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr2[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                challengeResultKt.getSDKReferenceNumber = 0;
                while (true) {
                    int i8 = challengeResultKt.getSDKReferenceNumber;
                    if (i8 >= i2) {
                        break;
                    }
                    char c6 = cArr2[i8];
                    challengeResultKt.getDeviceData = c6;
                    char c7 = cArr2[i8 + 1];
                    challengeResultKt.getSDKAppID = c7;
                    if (c6 == c7) {
                        cArr4[i8] = (char) (c6 - b);
                        cArr4[i8 + 1] = (char) (c7 - b);
                    } else {
                        Object[] objArr4 = new Object[13];
                        objArr4[12] = challengeResultKt;
                        objArr4[11] = Integer.valueOf(cCharValue);
                        objArr4[10] = challengeResultKt;
                        objArr4[9] = challengeResultKt;
                        objArr4[c5] = Integer.valueOf(cCharValue);
                        objArr4[7] = challengeResultKt;
                        objArr4[6] = challengeResultKt;
                        objArr4[5] = Integer.valueOf(cCharValue);
                        objArr4[4] = challengeResultKt;
                        objArr4[3] = challengeResultKt;
                        objArr4[2] = Integer.valueOf(cCharValue);
                        objArr4[1] = challengeResultKt;
                        objArr4[0] = challengeResultKt;
                        Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                        if (sDKTransactionID3 == null) {
                            c = '\n';
                            int iResolveSizeAndState = 1258 - View.resolveSizeAndState(0, 0, 0);
                            c2 = '\t';
                            char c8 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 34414);
                            int iIndexOf = TextUtils.indexOf("", "") + 41;
                            String str$$c = $$c((short) 0, (short) 0, 2);
                            Class cls2 = Integer.TYPE;
                            sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(iResolveSizeAndState, c8, iIndexOf, -307955329, false, str$$c, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        } else {
                            c = '\n';
                            c2 = '\t';
                        }
                        int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                        int i9 = challengeResultKt.ChallengeResultCancelled;
                        if (iIntValue == i9) {
                            Object[] objArr5 = new Object[11];
                            objArr5[c] = challengeResultKt;
                            objArr5[c2] = Integer.valueOf(cCharValue);
                            objArr5[c5] = challengeResultKt;
                            objArr5[7] = Integer.valueOf(cCharValue);
                            objArr5[6] = Integer.valueOf(cCharValue);
                            objArr5[5] = challengeResultKt;
                            objArr5[4] = challengeResultKt;
                            objArr5[3] = Integer.valueOf(cCharValue);
                            objArr5[2] = Integer.valueOf(cCharValue);
                            objArr5[1] = challengeResultKt;
                            objArr5[0] = challengeResultKt;
                            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                            if (sDKTransactionID4 == null) {
                                int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 2223;
                                char cResolveOpacity = (char) (Drawable.resolveOpacity(0, 0) + 53070);
                                int touchSlop = 21 - (ViewConfiguration.getTouchSlop() >> 8);
                                String str$$c2 = $$c((short) 0, (short) 0, $$a[0]);
                                Class cls3 = Integer.TYPE;
                                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(iResolveOpacity, cResolveOpacity, touchSlop, 246098488, false, str$$c2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                            int i10 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                            int i11 = challengeResultKt.getSDKReferenceNumber;
                            cArr4[i11] = cArr3[iIntValue2];
                            cArr4[i11 + 1] = cArr3[i10];
                        } else {
                            int i12 = challengeResultKt.AuthenticationRequestParameters;
                            int i13 = challengeResultKt.getSDKTransactionID;
                            if (i12 == i13) {
                                $11 = ($10 + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
                                int iD = c.D(challengeResultKt.getMessageVersion, cCharValue, 1, cCharValue);
                                challengeResultKt.getMessageVersion = iD;
                                int iD2 = c.D(i9, cCharValue, 1, cCharValue);
                                challengeResultKt.ChallengeResultCancelled = iD2;
                                int i14 = (i13 * cCharValue) + iD2;
                                int i15 = challengeResultKt.getSDKReferenceNumber;
                                cArr4[i15] = cArr3[(i12 * cCharValue) + iD];
                                cArr4[i15 + 1] = cArr3[i14];
                            } else {
                                int i16 = (i12 * cCharValue) + i9;
                                int i17 = (i13 * cCharValue) + challengeResultKt.getMessageVersion;
                                int i18 = challengeResultKt.getSDKReferenceNumber;
                                cArr4[i18] = cArr3[i16];
                                cArr4[i18 + 1] = cArr3[i17];
                            }
                        }
                    }
                    challengeResultKt.getSDKReferenceNumber += 2;
                }
            }
            for (int i19 = 0; i19 < i; i19++) {
                cArr4[i19] = (char) (cArr4[i19] ^ 13722);
            }
            String str2 = new String(cArr4);
            $11 = ($10 + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
            objArr[0] = str2;
        }

        private static /* synthetic */ getDeviceData[] getSDKAppID() {
            int i = getDeviceData + 59;
            getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                return new getDeviceData[]{APPLICATION_JSON, APPLICATION_JOSE};
            }
            getDeviceData[] getdevicedataArr = new getDeviceData[4];
            getdevicedataArr[0] = APPLICATION_JSON;
            getdevicedataArr[1] = APPLICATION_JOSE;
            return getdevicedataArr;
        }

        public static void getSDKTransactionID() {
            getSDKReferenceNumber = new char[]{30901, 30898, 30887, 30866, 30857, 30885, 30883, 30870, 30851, 30888, 30855, 30863, 30895, 30902, 30853, 30873, 30860, 30953, 30858, 30892, 30890, 30856, 30889, 30869, 30903};
            AuthenticationRequestParameters = (char) 19801;
        }

        public static void init$0() {
            $$a = new byte[]{57, -81, -39, 15};
            $$b = 51;
        }

        public static getDeviceData valueOf(String str) {
            getSDKTransactionID = (getDeviceData + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
            getDeviceData getdevicedata = (getDeviceData) Enum.valueOf(getDeviceData.class, str);
            int i = getSDKTransactionID + 1;
            getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                int i2 = 9 / 0;
            }
            return getdevicedata;
        }

        public static getDeviceData[] values() throws CloneNotSupportedException {
            int i = getDeviceData + 17;
            getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                return (getDeviceData[]) $VALUES.clone();
            }
            $VALUES.clone();
            throw null;
        }

        public final String getSDKReferenceNumber() {
            int i = getSDKTransactionID;
            String str = this.mValue;
            getDeviceData = (i + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return str;
        }

        @Override // java.lang.Enum
        public final String toString() {
            int i = getSDKTransactionID;
            String str = this.mValue;
            getDeviceData = (i + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return str;
        }

        public final C0005getSDKReferenceNumber getSDKAppID(Charset charset) {
            C0005getSDKReferenceNumber c0005getSDKReferenceNumber = new C0005getSDKReferenceNumber(this, charset);
            getDeviceData = (getSDKTransactionID + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return c0005getSDKReferenceNumber;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0066 A[PHI: r9
      0x0066: PHI (r9v2 java.lang.String[]) = (r9v1 java.lang.String[]), (r9v7 java.lang.String[]) binds: [B:8:0x0064, B:5:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.nio.charset.Charset getDeviceData(java.lang.String r9) throws java.lang.Throwable {
        /*
            int r0 = atd.d.getSDKReferenceNumber.getSDKReferenceNumber
            int r0 = r0 + 123
            int r1 = r0 % 128
            atd.d.getSDKReferenceNumber.getSDKAppID = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 14
            r3 = 60056(0xea98, float:8.4156E-41)
            r4 = 1
            java.lang.String r5 = ""
            r6 = 0
            if (r0 != 0) goto L3e
            int r0 = android.text.TextUtils.getOffsetBefore(r5, r4)
            int r0 = r0 + 9
            int r7 = android.text.TextUtils.indexOf(r5, r5, r4)
            int r3 = r3 >> r7
            char r3 = (char) r3
            r7 = 100
            char r8 = android.text.AndroidCharacter.getMirror(r2)
            int r7 = r7 / r8
            java.lang.Object[] r8 = new java.lang.Object[r4]
            a(r0, r3, r7, r8)
            r0 = r8[r6]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String[] r9 = r9.split(r0)
            int r0 = r9.length
            if (r0 <= 0) goto La4
            goto L66
        L3e:
            int r0 = android.text.TextUtils.getOffsetBefore(r5, r6)
            int r0 = r0 + 13
            int r7 = android.text.TextUtils.indexOf(r5, r5, r6)
            int r7 = r7 + r3
            char r3 = (char) r7
            r7 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r7)
            int r7 = 49 - r7
            java.lang.Object[] r8 = new java.lang.Object[r4]
            a(r0, r3, r7, r8)
            r0 = r8[r6]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String[] r9 = r9.split(r0)
            int r0 = r9.length
            if (r0 <= r4) goto La4
        L66:
            int r0 = android.text.TextUtils.getCapsMode(r5, r6, r6)
            int r0 = r0 + r2
            int r2 = android.text.TextUtils.getOffsetAfter(r5, r6)
            char r2 = (char) r2
            r3 = 0
            float r5 = android.graphics.PointF.length(r3, r3)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            int r3 = r3 + 7
            java.lang.Object[] r5 = new java.lang.Object[r4]
            a(r0, r2, r3, r5)
            r0 = r5[r6]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r2 = r9[r6]
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto La4
            int r0 = atd.d.getSDKReferenceNumber.getSDKAppID
            int r0 = r0 + 19
            int r2 = r0 % 128
            atd.d.getSDKReferenceNumber.getSDKReferenceNumber = r2
            int r0 = r0 % 2
            if (r0 == 0) goto La1
            r9 = r9[r6]     // Catch: java.lang.IllegalArgumentException -> La4
        L9c:
            java.nio.charset.Charset r9 = java.nio.charset.Charset.forName(r9)     // Catch: java.lang.IllegalArgumentException -> La4
            return r9
        La1:
            r9 = r9[r4]     // Catch: java.lang.IllegalArgumentException -> La4
            goto L9c
        La4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.getDeviceData(java.lang.String):java.nio.charset.Charset");
    }

    /* JADX INFO: renamed from: atd.d.getSDKReferenceNumber$getSDKReferenceNumber, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0005getSDKReferenceNumber {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static char AuthenticationRequestParameters;
        private static long ChallengeResultCancelled;
        private static char[] getDeviceData;
        private static int getMessageVersion;
        private static int getSDKEphemeralPublicKey;
        private static char[] getSDKTransactionID;
        private final Charset getSDKAppID;
        private final getDeviceData getSDKReferenceNumber;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r6, byte r7, int r8) {
            /*
                byte[] r0 = atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber.$$c
                int r6 = 122 - r6
                int r8 = r8 + 4
                int r7 = r7 * 4
                int r7 = r7 + 1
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
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber.$$e(byte, byte, int):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            getMessageVersion = 0;
            getSDKEphemeralPublicKey = 1;
            getSDKTransactionID = new char[]{30901, 30895, 30971, 30889, 30884, 30899, 30955, 30902, 30887, 30894, 30882, 30953, 30880, 30893, 30973, 30855, 30881, 30900, 30952, 30883, 30888, 30885, 30863, 30890, 30898};
            AuthenticationRequestParameters = (char) 19801;
            getDeviceData = new char[]{64332, 4512, 11919, 15350, 20686, 27947, 31259, 38710, 44118, 47801, 55197, 60568, 63980, 5828, 9011, 14414, 21854, 25169, 30901, 38272, 41716, 49098, 54491, 7854, 62530, 52077, 56852, 46380, 35017, 40953, 29396, 18868, 24411, 12927, 2426, 7182, 62246, 50897, 56748, 45199, 34737, 40215, 28759, 18179, 23072, 12577, 1219, 7140, 61061, 50613, 56151, 44660, 34070, 38940, 28636, 17097, 23011, 51693, 8964, 7212, 2373, 25204, 48885, 21515, 27503, 32330, 5486, 10378, 16288, 53973, 59896, 65309, 37435, 43306, 48198, 35892};
            ChallengeResultCancelled = -2759849499743740179L;
        }

        public C0005getSDKReferenceNumber(getDeviceData getdevicedata, Charset charset) {
            this.getSDKReferenceNumber = getdevicedata;
            this.getSDKAppID = charset == null ? atd.e.getSDKAppID.getSDKAppID : charset;
        }

        private static void a(String str, int i, byte b, Object[] objArr) throws Throwable {
            float f;
            long j;
            int i2;
            char c;
            char c2;
            char c3;
            char c4;
            char[] charArray = str != null ? str.toCharArray() : str;
            ChallengeResultKt challengeResultKt = new ChallengeResultKt();
            char[] cArr = getSDKTransactionID;
            Class cls = Integer.TYPE;
            char c5 = 2;
            if (cArr != null) {
                int length = cArr.length;
                f = BitmapDescriptorFactory.HUE_RED;
                char[] cArr2 = new char[length];
                int i3 = 0;
                j = 0;
                while (i3 < length) {
                    int i4 = $11 + 123;
                    $10 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i4 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                            Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-317146529);
                            if (sDKTransactionID == null) {
                                sDKTransactionID = atd.e.ChallengeResult.getDeviceData(View.getDefaultSize(0, 0) + 2158, (char) (ViewConfiguration.getScrollBarSize() >> 8), 37 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 829471823, false, $$e((byte) 57, (byte) 0, -1), new Class[]{cls});
                            }
                            cArr2[i3] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } else {
                        Object[] objArr3 = {Integer.valueOf(cArr[i3])};
                        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-317146529);
                        if (sDKTransactionID2 == null) {
                            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2158 - (KeyEvent.getMaxKeyCode() >> 16), (char) (KeyEvent.getMaxKeyCode() >> 16), 37 - (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 829471823, false, $$e((byte) 57, (byte) 0, -1), new Class[]{cls});
                        }
                        cArr2[i3] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                        i3++;
                    }
                }
                cArr = cArr2;
            } else {
                f = BitmapDescriptorFactory.HUE_RED;
                j = 0;
            }
            Object[] objArr4 = {Integer.valueOf(AuthenticationRequestParameters)};
            Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-317146529);
            if (sDKTransactionID3 == null) {
                sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2157 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), 37 - (SystemClock.elapsedRealtimeNanos() > j ? 1 : (SystemClock.elapsedRealtimeNanos() == j ? 0 : -1)), 829471823, false, $$e((byte) 57, (byte) 0, -1), new Class[]{cls});
            }
            char cCharValue = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                $10 = ($11 + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
                i2 = i - 1;
                cArr3[i2] = (char) (charArray[i2] - b);
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                challengeResultKt.getSDKReferenceNumber = 0;
                while (true) {
                    int i5 = challengeResultKt.getSDKReferenceNumber;
                    if (i5 >= i2) {
                        break;
                    }
                    char c6 = charArray[i5];
                    challengeResultKt.getDeviceData = c6;
                    char c7 = charArray[i5 + 1];
                    challengeResultKt.getSDKAppID = c7;
                    if (c6 == c7) {
                        int i6 = $11 + 93;
                        c = c5;
                        $10 = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                        if (i6 % 2 != 0) {
                            cArr3[i5] = (char) (c6 / b);
                            cArr3[i5] = (char) (c7 + b);
                        } else {
                            cArr3[i5] = (char) (c6 - b);
                            cArr3[i5 + 1] = (char) (c7 - b);
                        }
                    } else {
                        c = c5;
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
                        objArr5[c] = Integer.valueOf(cCharValue);
                        objArr5[1] = challengeResultKt;
                        objArr5[0] = challengeResultKt;
                        Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(835518319);
                        if (sDKTransactionID4 == null) {
                            c2 = '\n';
                            int i7 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1257;
                            c3 = '\t';
                            char c8 = (char) ((ViewConfiguration.getScrollFriction() > f ? 1 : (ViewConfiguration.getScrollFriction() == f ? 0 : -1)) + 34413);
                            int pressedStateDuration = 41 - (ViewConfiguration.getPressedStateDuration() >> 16);
                            c4 = 7;
                            String str$$e = $$e((byte) 55, (byte) 0, -1);
                            Class cls2 = Integer.TYPE;
                            sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(i7, c8, pressedStateDuration, -307955329, false, str$$e, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                        } else {
                            c2 = '\n';
                            c3 = '\t';
                            c4 = 7;
                        }
                        int iIntValue = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                        int i8 = challengeResultKt.ChallengeResultCancelled;
                        if (iIntValue == i8) {
                            Object[] objArr6 = new Object[11];
                            objArr6[c2] = challengeResultKt;
                            objArr6[c3] = Integer.valueOf(cCharValue);
                            objArr6[8] = challengeResultKt;
                            objArr6[c4] = Integer.valueOf(cCharValue);
                            objArr6[6] = Integer.valueOf(cCharValue);
                            objArr6[5] = challengeResultKt;
                            objArr6[4] = challengeResultKt;
                            objArr6[3] = Integer.valueOf(cCharValue);
                            objArr6[c] = Integer.valueOf(cCharValue);
                            objArr6[1] = challengeResultKt;
                            objArr6[0] = challengeResultKt;
                            Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(-758961112);
                            if (sDKTransactionID5 == null) {
                                int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 2223;
                                char cIndexOf = (char) (53069 - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 21;
                                String str$$e2 = $$e((byte) 0, (byte) 0, -1);
                                Class cls3 = Integer.TYPE;
                                sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(touchSlop, cIndexOf, iMakeMeasureSpec, 246098488, false, str$$e2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                            }
                            int iIntValue2 = ((Integer) ((Method) sDKTransactionID5).invoke(null, objArr6)).intValue();
                            int i9 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                            int i10 = challengeResultKt.getSDKReferenceNumber;
                            cArr3[i10] = cArr[iIntValue2];
                            cArr3[i10 + 1] = cArr[i9];
                        } else {
                            int i11 = challengeResultKt.AuthenticationRequestParameters;
                            int i12 = challengeResultKt.getSDKTransactionID;
                            int i13 = challengeResultKt.getMessageVersion;
                            if (i11 == i12) {
                                int iD = c.D(i13, cCharValue, 1, cCharValue);
                                challengeResultKt.getMessageVersion = iD;
                                int iD2 = c.D(i8, cCharValue, 1, cCharValue);
                                challengeResultKt.ChallengeResultCancelled = iD2;
                                int i14 = (i12 * cCharValue) + iD2;
                                int i15 = challengeResultKt.getSDKReferenceNumber;
                                cArr3[i15] = cArr[(i11 * cCharValue) + iD];
                                cArr3[i15 + 1] = cArr[i14];
                            } else {
                                int i16 = (i11 * cCharValue) + i8;
                                int i17 = challengeResultKt.getSDKReferenceNumber;
                                cArr3[i17] = cArr[i16];
                                cArr3[i17 + 1] = cArr[(i12 * cCharValue) + i13];
                            }
                        }
                    }
                    challengeResultKt.getSDKReferenceNumber += 2;
                    c5 = c;
                }
            }
            $10 = ($11 + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
            for (int i18 = 0; i18 < i; i18++) {
                cArr3[i18] = (char) (cArr3[i18] ^ 13722);
            }
            objArr[0] = new String(cArr3);
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x027f  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0280  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void b(char r33, int r34, int r35, java.lang.Object[] r36) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 657
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber.b(char, int, int, java.lang.Object[]):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void c(short r6, int r7, int r8, java.lang.Object[] r9) {
            /*
                int r7 = 34 - r7
                int r8 = 104 - r8
                int r0 = r6 + 2
                byte[] r1 = atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber.$$a
                byte[] r0 = new byte[r0]
                int r6 = r6 + 1
                r2 = 0
                if (r1 != 0) goto L13
                r3 = r6
                r8 = r7
                r4 = r2
                goto L2a
            L13:
                r3 = r2
            L14:
                int r7 = r7 + 1
                byte r4 = (byte) r8
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L25:
                r3 = r1[r7]
                r5 = r8
                r8 = r7
                r7 = r5
            L2a:
                int r7 = r7 + r3
                int r7 = r7 + (-2)
                r3 = r8
                r8 = r7
                r7 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber.c(short, int, int, java.lang.Object[]):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x02cd  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object[] getDeviceData(android.content.Context r38, int r39, int r40, int r41) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1451
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.d.getSDKReferenceNumber.C0005getSDKReferenceNumber.getDeviceData(android.content.Context, int, int, int):java.lang.Object[]");
        }

        public static void init$0() {
            $$a = new byte[]{63, -107, 81, -105, 0, 17, -31, -13, 9, -8, 49, 2, -37, -3, 0, 17, -31, -13, 9, 11, 32, -15, 15, 7, -16, 4, 19, -9, 8, 1, -35, -3, 3, -3, 3, -50};
            $$b = 135;
        }

        public static void init$1() {
            $$c = new byte[]{23, 71, -23, -123};
            $$d = 153;
        }

        public final getDeviceData AuthenticationRequestParameters() {
            int i = getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
            getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i2 = i % 2;
            getDeviceData getdevicedata = this.getSDKReferenceNumber;
            if (i2 == 0) {
                return getdevicedata;
            }
            throw null;
        }

        public final String getSDKAppID() throws Throwable {
            StringBuilder sb = new StringBuilder();
            sb.append(this.getSDKReferenceNumber.getSDKReferenceNumber());
            Object[] objArr = new Object[1];
            a("㖾", TextUtils.getTrimmedLength("") + 1, (byte) (TextUtils.lastIndexOf("", '0', 0) + 30), objArr);
            sb.append(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            a("\u0018\u0006\u0007\u0012\u0004\u000f㘵", View.MeasureSpec.getSize(0) + 7, (byte) (71 - (ViewConfiguration.getEdgeSlop() >> 16)), objArr2);
            sb.append(((String) objArr2[0]).intern());
            Object[] objArr3 = new Object[1];
            a("㗸", (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 1, (byte) ((-16777135) - Color.rgb(0, 0, 0)), objArr3);
            sb.append(((String) objArr3[0]).intern());
            sb.append(this.getSDKAppID.name());
            String string = sb.toString();
            getMessageVersion = (getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return string;
        }

        public final String toString() throws Throwable {
            getSDKEphemeralPublicKey = (getMessageVersion + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
            String sDKAppID = getSDKAppID();
            getMessageVersion = (getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return sDKAppID;
        }

        public final Charset getDeviceData() {
            int i = getMessageVersion;
            Charset charset = this.getSDKAppID;
            getSDKEphemeralPublicKey = (i + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return charset;
        }
    }
}
