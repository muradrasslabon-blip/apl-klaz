package atd.g;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.ChallengeResultError;
import atd.bb.ChallengeResultTimeout;
import atd.e.ChallengeResult;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface AuthenticationRequestParameters {

    /* JADX INFO: renamed from: atd.g.AuthenticationRequestParameters$AuthenticationRequestParameters, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0006AuthenticationRequestParameters implements getSDKTransactionID {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int AuthenticationRequestParameters;
        private static int BuildConfig;
        private static final atd.aa.getSDKReferenceNumber getDeviceData;
        private static int getMessageVersion;
        public static final C0006AuthenticationRequestParameters getSDKAppID;
        private static char[] getSDKReferenceNumber;
        private static int getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r7, short r8, int r9) {
            /*
                byte[] r0 = atd.g.AuthenticationRequestParameters.C0006AuthenticationRequestParameters.$$a
                int r8 = r8 * 2
                int r8 = 3 - r8
                int r9 = r9 + 107
                int r7 = r7 * 4
                int r7 = 1 - r7
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r9 = r8
                r3 = r0
                r4 = r2
                r0 = r7
                goto L2d
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                int r8 = r8 + 1
                if (r4 != r7) goto L26
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L26:
                r3 = r0[r8]
                r6 = r9
                r9 = r8
                r8 = r3
                r3 = r0
                r0 = r6
            L2d:
                int r8 = r8 + r0
                r0 = r9
                r9 = r8
                r8 = r0
                r0 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.g.AuthenticationRequestParameters.C0006AuthenticationRequestParameters.$$c(int, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            getMessageVersion = 0;
            BuildConfig = 1;
            AuthenticationRequestParameters = 0;
            getSDKTransactionID = 1;
            AuthenticationRequestParameters();
            getSDKAppID = new C0006AuthenticationRequestParameters();
            getDeviceData = atd.aa.getSDKReferenceNumber.DEVICE_DATA_FAILURE;
            int i = BuildConfig + 59;
            getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                throw null;
            }
        }

        private C0006AuthenticationRequestParameters() {
        }

        public static void AuthenticationRequestParameters() {
            getSDKReferenceNumber = new char[]{63416, 63457, 63459, 63457, 63485, 63460, 63442, 63444, 63461, 63461, 63453, 63451, 63467, 63459, 63484, 63487, 63456, 63487, 63485, 63483, 63487, 63470};
        }

        private static void a(int[] iArr, String str, boolean z, Object[] objArr) throws Throwable {
            int i;
            byte[] bArr;
            int i2;
            String str2 = str;
            int i3 = $10 + 75;
            $11 = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
            Object bytes = str2;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr2 = (byte[]) bytes;
            ChallengeResultError challengeResultError = new ChallengeResultError();
            int i4 = iArr[0];
            byte b = 1;
            int i5 = iArr[1];
            int i6 = iArr[2];
            int i7 = iArr[3];
            char[] cArr = getSDKReferenceNumber;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                i = 2;
                int i8 = 0;
                while (i8 < length) {
                    byte b2 = b;
                    int i9 = $11 + 19;
                    $10 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i9 % 2 != 0) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i8])};
                            Object sDKTransactionID = ChallengeResult.getSDKTransactionID(754517312);
                            if (sDKTransactionID == null) {
                                bArr = bArr2;
                                i2 = i8;
                                sDKTransactionID = ChallengeResult.getDeviceData(2944 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), 36 - TextUtils.indexOf((CharSequence) "", '0', 0), -258931888, false, $$c(0, (short) 0, 0), new Class[]{cls});
                            } else {
                                bArr = bArr2;
                                i2 = i8;
                            }
                            cArr2[i2] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                            b = b2;
                            bArr2 = bArr;
                            i8 = i2;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } else {
                        byte[] bArr3 = bArr2;
                        int i10 = i8;
                        Object[] objArr3 = {Integer.valueOf(cArr[i10])};
                        Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(754517312);
                        if (sDKTransactionID2 == null) {
                            sDKTransactionID2 = ChallengeResult.getDeviceData((ViewConfiguration.getDoubleTapTimeout() >> 16) + 2943, (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 37 - (ViewConfiguration.getTapTimeout() >> 16), -258931888, false, $$c(0, (short) 0, 0), new Class[]{cls});
                        }
                        cArr2[i10] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                        i8 = i10 + 1;
                        b = b2;
                        bArr2 = bArr3;
                    }
                }
                cArr = cArr2;
            } else {
                i = 2;
            }
            byte[] bArr4 = bArr2;
            byte b3 = b;
            char[] cArr3 = new char[i5];
            System.arraycopy(cArr, i4, cArr3, 0, i5);
            if (bArr4 != null) {
                char[] cArr4 = new char[i5];
                challengeResultError.AuthenticationRequestParameters = 0;
                char c = 0;
                while (true) {
                    int i11 = challengeResultError.AuthenticationRequestParameters;
                    if (i11 >= i5) {
                        break;
                    }
                    $11 = ($10 + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    byte b4 = b3;
                    if (bArr4[i11] == b4) {
                        char c2 = cArr3[i11];
                        Object[] objArr4 = new Object[i];
                        objArr4[b4] = Integer.valueOf(c);
                        objArr4[0] = Integer.valueOf(c2);
                        Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(788825057);
                        if (sDKTransactionID3 == null) {
                            sDKTransactionID3 = ChallengeResult.getDeviceData(ImageFormat.getBitsPerPixel(0) + 3096, (char) ((KeyEvent.getMaxKeyCode() >> 16) + 14367), 18 - Color.argb(0, 0, 0, 0), -210991631, false, $$c(0, (short) 0, 1), new Class[]{cls, cls});
                        }
                        cArr4[i11] = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
                    } else {
                        Object[] objArr5 = {Integer.valueOf(cArr3[i11]), Integer.valueOf(c)};
                        Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(-565071239);
                        if (sDKTransactionID4 == null) {
                            sDKTransactionID4 = ChallengeResult.getDeviceData(2774 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (Color.alpha(0) + 13060), KeyEvent.normalizeMetaState(0) + 25, 37336169, false, $$c(0, (short) 0, 3), new Class[]{cls, cls});
                        }
                        cArr4[i11] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                    }
                    c = cArr4[challengeResultError.AuthenticationRequestParameters];
                    Object[] objArr6 = {challengeResultError, challengeResultError};
                    Object sDKTransactionID5 = ChallengeResult.getSDKTransactionID(2107237619);
                    if (sDKTransactionID5 == null) {
                        sDKTransactionID5 = ChallengeResult.getDeviceData(2277 - MotionEvent.axisFromString(""), (char) (ExpandableListView.getPackedPositionChild(0L) + 65523), KeyEvent.normalizeMetaState(0) + 34, -1577983261, false, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID5).invoke(null, objArr6);
                    i = 2;
                    b3 = 1;
                }
                cArr3 = cArr4;
            }
            if (i7 > 0) {
                $10 = ($11 + 67) % UserVerificationMethods.USER_VERIFY_PATTERN;
                char[] cArr5 = new char[i5];
                System.arraycopy(cArr3, 0, cArr5, 0, i5);
                int i12 = i5 - i7;
                System.arraycopy(cArr5, 0, cArr3, i12, i7);
                System.arraycopy(cArr5, i7, cArr3, 0, i12);
            }
            if (z) {
                char[] cArr6 = new char[i5];
                challengeResultError.AuthenticationRequestParameters = 0;
                while (true) {
                    int i13 = challengeResultError.AuthenticationRequestParameters;
                    if (i13 >= i5) {
                        break;
                    }
                    cArr6[i13] = cArr3[(i5 - i13) - 1];
                    challengeResultError.AuthenticationRequestParameters = i13 + 1;
                }
                cArr3 = cArr6;
            }
            if (i6 > 0) {
                int i14 = ($11 + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
                $10 = i14;
                challengeResultError.AuthenticationRequestParameters = 0;
                $11 = (i14 + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
                while (true) {
                    int i15 = challengeResultError.AuthenticationRequestParameters;
                    if (i15 >= i5) {
                        break;
                    }
                    cArr3[i15] = (char) (cArr3[i15] - iArr[2]);
                    challengeResultError.AuthenticationRequestParameters = i15 + 1;
                }
            }
            objArr[0] = new String(cArr3);
        }

        public static void init$0() {
            $$a = new byte[]{118, -50, -83, 89};
            $$b = 235;
        }

        public final boolean equals(Object obj) {
            int i = getSDKTransactionID;
            int i2 = i + 97;
            int i3 = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            AuthenticationRequestParameters = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0006AuthenticationRequestParameters)) {
                AuthenticationRequestParameters = (i + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return false;
            }
            getSDKTransactionID = (i3 + 67) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return true;
        }

        @Override // atd.g.AuthenticationRequestParameters.getSDKTransactionID
        public final atd.aa.getSDKReferenceNumber getSDKTransactionID() {
            int i = getSDKTransactionID + 23;
            int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            AuthenticationRequestParameters = i2;
            if (i % 2 != 0) {
                throw null;
            }
            atd.aa.getSDKReferenceNumber getsdkreferencenumber = getDeviceData;
            getSDKTransactionID = (i2 + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return getsdkreferencenumber;
        }

        public final int hashCode() {
            int i = getSDKTransactionID + 123;
            int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            AuthenticationRequestParameters = i2;
            if (i % 2 != 0) {
                throw null;
            }
            getSDKTransactionID = (i2 + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return -510112540;
        }

        public final String toString() throws Throwable {
            getSDKTransactionID = (AuthenticationRequestParameters + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
            Object[] objArr = new Object[1];
            a(new int[]{0, 22, 0, 0}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", true, objArr);
            String strIntern = ((String) objArr[0]).intern();
            AuthenticationRequestParameters = (getSDKTransactionID + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return strIntern;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID implements getSDKTransactionID {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char[] AuthenticationRequestParameters;
        private static int BuildConfig;
        private static boolean ChallengeResult;
        private static int ChallengeResultCancelled;
        private static final atd.aa.getSDKReferenceNumber getDeviceData;
        private static int getMessageVersion;
        private static int getSDKAppID;
        private static int getSDKEphemeralPublicKey;
        private static boolean getSDKReferenceNumber;
        public static final getSDKAppID getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(byte r5, short r6, int r7) {
            /*
                byte[] r0 = atd.g.AuthenticationRequestParameters.getSDKAppID.$$a
                int r5 = r5 * 2
                int r1 = 1 - r5
                int r6 = r6 * 2
                int r6 = 3 - r6
                int r7 = r7 * 4
                int r7 = 115 - r7
                byte[] r1 = new byte[r1]
                r2 = 0
                int r5 = 0 - r5
                if (r0 != 0) goto L19
                r3 = r5
                r7 = r6
                r4 = r2
                goto L2e
            L19:
                r3 = r7
                r7 = r6
                r6 = r3
                r3 = r2
            L1d:
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r5) goto L2a
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L2a:
                int r7 = r7 + 1
                r3 = r0[r7]
            L2e:
                int r3 = -r3
                int r6 = r6 + r3
                r3 = r4
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.g.AuthenticationRequestParameters.getSDKAppID.$$c(byte, short, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            getMessageVersion = 0;
            getSDKEphemeralPublicKey = 1;
            BuildConfig = 0;
            ChallengeResultCancelled = 1;
            getDeviceData();
            getSDKTransactionID = new getSDKAppID();
            getDeviceData = atd.aa.getSDKReferenceNumber.DEVICE_DATA_FAILURE;
            int i = getSDKEphemeralPublicKey + 21;
            getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                throw null;
            }
        }

        private getSDKAppID() {
        }

        private static void a(int i, String str, int[] iArr, String str2, Object[] objArr) throws Throwable {
            char[] charArray;
            int length;
            char[] cArr;
            int i2;
            int i3;
            String str3 = str2;
            Object obj = str3;
            if (str3 != null) {
                byte[] bytes = str3.getBytes("ISO-8859-1");
                $10 = ($11 + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
                obj = bytes;
            }
            byte[] bArr = (byte[]) obj;
            int i4 = 2;
            if (str != null) {
                int i5 = $11 + 77;
                $10 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i5 % 2 != 0) {
                    charArray = str.toCharArray();
                    int i6 = 66 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            char[] cArr2 = charArray;
            ChallengeResultTimeout challengeResultTimeout = new ChallengeResultTimeout();
            char[] cArr3 = AuthenticationRequestParameters;
            Class cls = Integer.TYPE;
            if (cArr3 != null) {
                int i7 = $10 + 1;
                $11 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i7 % 2 == 0) {
                    length = cArr3.length;
                    cArr = new char[length];
                    i2 = 1;
                } else {
                    length = cArr3.length;
                    cArr = new char[length];
                    i2 = 0;
                }
                while (i2 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr3[i2])};
                        Object sDKTransactionID = ChallengeResult.getSDKTransactionID(887083134);
                        if (sDKTransactionID == null) {
                            i3 = i4;
                            sDKTransactionID = ChallengeResult.getDeviceData(2555 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (char) (48599 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), KeyEvent.keyCodeFromString("") + 31, -390605202, false, $$c((byte) 0, (short) 0, 1), new Class[]{cls});
                        } else {
                            i3 = i4;
                        }
                        cArr[i2] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        i2++;
                        $11 = ($10 + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
                        i4 = i3;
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
            int i8 = i4;
            Object[] objArr3 = {Integer.valueOf(getSDKAppID)};
            Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(-1144184369);
            if (sDKTransactionID2 == null) {
                sDKTransactionID2 = ChallengeResult.getDeviceData(MotionEvent.axisFromString("") + 148, (char) (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 31 - Process.getGidForName(""), 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
            if (ChallengeResult) {
                int i9 = $11 + 59;
                $10 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i10 = i9 % 2;
                int length2 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length2;
                char[] cArr4 = new char[length2];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i11 = challengeResultTimeout.getSDKAppID;
                    int i12 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i11 >= i12) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    int i13 = $11 + 63;
                    $10 = i13 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i13 % 2 != 0) {
                        cArr4[i11] = (char) (cArr3[bArr[i12 + i11] >> i] / iIntValue);
                        Object[] objArr4 = new Object[i8];
                        objArr4[1] = challengeResultTimeout;
                        objArr4[0] = challengeResultTimeout;
                        Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(1124287645);
                        if (sDKTransactionID3 == null) {
                            sDKTransactionID3 = ChallengeResult.getDeviceData(1696 - MotionEvent.axisFromString(""), (char) KeyEvent.getDeadChar(0, 0), Color.red(0) + 29, -1620360563, false, $$c((byte) 0, (short) 0, 0), new Class[]{Object.class, Object.class});
                        }
                        ((Method) sDKTransactionID3).invoke(null, objArr4);
                    } else {
                        cArr4[i11] = (char) (cArr3[bArr[(i12 - 1) - i11] + i] - iIntValue);
                        Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                        Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(1124287645);
                        if (sDKTransactionID4 == null) {
                            sDKTransactionID4 = ChallengeResult.getDeviceData((AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 1697, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 29 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), -1620360563, false, $$c((byte) 0, (short) 0, 0), new Class[]{Object.class, Object.class});
                        }
                        ((Method) sDKTransactionID4).invoke(null, objArr5);
                    }
                    i8 = 2;
                }
            } else if (getSDKReferenceNumber) {
                int length3 = cArr2.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                char[] cArr5 = new char[length3];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i14 = challengeResultTimeout.getSDKAppID;
                    int i15 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i14 >= i15) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    cArr5[i14] = (char) (cArr3[cArr2[(i15 - 1) - i14] - i] - iIntValue);
                    Object[] objArr6 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID5 = ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID5 == null) {
                        sDKTransactionID5 = ChallengeResult.getDeviceData(1696 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 29 - TextUtils.getCapsMode("", 0, 0), -1620360563, false, $$c((byte) 0, (short) 0, 0), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID5).invoke(null, objArr6);
                }
            } else {
                int length4 = iArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length4;
                char[] cArr6 = new char[length4];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i16 = challengeResultTimeout.getSDKAppID;
                    int i17 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i16 >= i17) {
                        objArr[0] = new String(cArr6);
                        return;
                    } else {
                        cArr6[i16] = (char) (cArr3[iArr[(i17 - 1) - i16] - i] - iIntValue);
                        challengeResultTimeout.getSDKAppID = i16 + 1;
                    }
                }
            }
        }

        public static void getDeviceData() {
            AuthenticationRequestParameters = new char[]{21749, 21784, 21777, 21783, 21741, 21731, 21760};
            getSDKAppID = 1286296716;
            getSDKReferenceNumber = true;
            ChallengeResult = true;
        }

        public static void init$0() {
            $$a = new byte[]{60, 58, 23, -117};
            $$b = 230;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                ChallengeResultCancelled = (BuildConfig + 9) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return true;
            }
            if (obj instanceof getSDKAppID) {
                return true;
            }
            ChallengeResultCancelled = (BuildConfig + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return false;
        }

        @Override // atd.g.AuthenticationRequestParameters.getSDKTransactionID
        public final atd.aa.getSDKReferenceNumber getSDKTransactionID() {
            int i = BuildConfig;
            int i2 = i + 119;
            ChallengeResultCancelled = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 == 0) {
                throw null;
            }
            atd.aa.getSDKReferenceNumber getsdkreferencenumber = getDeviceData;
            ChallengeResultCancelled = (i + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return getsdkreferencenumber;
        }

        public final int hashCode() {
            int i = ChallengeResultCancelled + 49;
            BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                return 82294022;
            }
            int i2 = 82 / 0;
            return 82294022;
        }

        public final String toString() throws Throwable {
            BuildConfig = (ChallengeResultCancelled + 59) % UserVerificationMethods.USER_VERIFY_PATTERN;
            Object[] objArr = new Object[1];
            a(ExpandableListView.getPackedPositionGroup(0L) + 127, null, null, "\u0083\u0087\u0085\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0082\u0081", objArr);
            String strIntern = ((String) objArr[0]).intern();
            int i = BuildConfig + 99;
            ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                int i2 = 79 / 0;
            }
            return strIntern;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber implements AuthenticationRequestParameters {
        public static int getDeviceData = 0;
        private static int getSDKAppID = 0;
        private static int getSDKReferenceNumber = 1;
        public static int getSDKTransactionID;
        private final JSONObject AuthenticationRequestParameters;

        public getSDKReferenceNumber(JSONObject jSONObject) {
            jSONObject.getClass();
            this.AuthenticationRequestParameters = jSONObject;
        }

        public static int getDeviceData() {
            int i = getSDKTransactionID;
            int i2 = i % 7986048;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return getDeviceData;
            }
            int iMyPid = Process.myPid();
            getDeviceData = iMyPid;
            return iMyPid;
        }

        public final JSONObject AuthenticationRequestParameters() {
            int i = getSDKReferenceNumber;
            int i2 = i & 83;
            int i3 = (i | 83) & (~i2);
            int i4 = -(-(i2 << 1));
            int i5 = (i3 & i4) + (i3 | i4);
            int i6 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            getSDKAppID = i6;
            int i7 = i5 % 2;
            JSONObject jSONObject = this.AuthenticationRequestParameters;
            if (i7 != 0) {
                throw null;
            }
            getSDKReferenceNumber = androidx.room.coroutines.f.d(i6 & 15, ~(-(-(i6 | 15))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public interface getSDKTransactionID extends AuthenticationRequestParameters {
        atd.aa.getSDKReferenceNumber getSDKTransactionID();
    }
}
