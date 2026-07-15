package atd.m;

import android.app.Application;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.ChallengeResultTimeout;
import atd.bb.onCompletion;
import atd.e.ChallengeResult;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class BuildConfig extends getSDKAppID {
    private static char AuthenticationRequestParameters = 0;
    private static int ChallengeResult = 0;
    private static int ChallengeResultCancelled = 1;
    private static int getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static char getSDKAppID;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;

    static {
        AuthenticationRequestParameters();
        TextUtils.lastIndexOf("", '0', 0, 0);
        new AuthenticationRequestParameters((byte) 0);
        getMessageVersion = (ChallengeResult + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildConfig(Application application) {
        super(application);
        application.getClass();
    }

    public static void AuthenticationRequestParameters() {
        getSDKTransactionID = (char) 16592;
        AuthenticationRequestParameters = (char) 28554;
        getSDKReferenceNumber = (char) 23694;
        getSDKAppID = (char) 18039;
    }

    private float getSDKTransactionID() {
        ChallengeResultCancelled = (getDeviceData + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        float fM30constructorimpl = DeviceParameterResult.Success.FloatValue.m30constructorimpl(getSDKAppID().ydpi);
        getDeviceData = (ChallengeResultCancelled + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return fM30constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        getDeviceData = (ChallengeResultCancelled + 31) % UserVerificationMethods.USER_VERIFY_PATTERN;
        DeviceParameterResult.Success.FloatValue floatValueM29boximpl = DeviceParameterResult.Success.FloatValue.m29boximpl(getSDKTransactionID());
        int i = ChallengeResultCancelled + FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return floatValueM29boximpl;
        }
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static int AuthenticationRequestParameters;
        private static boolean BuildConfig;
        private static int getDeviceData;
        private static boolean getMessageVersion;
        private static char getSDKAppID;
        private static char[] getSDKReferenceNumber;
        private static long getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r6, short r7, byte r8) {
            /*
                int r6 = r6 * 4
                int r6 = r6 + 4
                byte[] r0 = atd.m.BuildConfig.AuthenticationRequestParameters.$$a
                int r7 = r7 * 2
                int r7 = 1 - r7
                int r8 = 119 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r7
                r5 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r7) goto L22
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L22:
                r3 = r0[r6]
            L24:
                int r6 = r6 + 1
                int r8 = r8 + r3
                r3 = r5
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.m.BuildConfig.AuthenticationRequestParameters.$$c(int, short, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            getSDKTransactionID = 1905653906042338631L;
            AuthenticationRequestParameters = -2038612665;
            getSDKAppID = (char) 6419;
            getSDKReferenceNumber = new char[]{21837, 21835, 21859, 21885, 21850, 21881, 21839, 21912, 21906, 21916, 21913, 21911, 21880, 21806, 21874, 21907, 21868, 21891, 21905, 21871, 21848, 21869, 21890, 21894, 21886, 21909, 21915, 21918, 21883, 21879, 21904, 21917, 21908, 21888, 21895, 21872, 21862, 21827, 21854, 21831, 21914};
            getDeviceData = 1286296846;
            BuildConfig = true;
            getMessageVersion = true;
        }

        private AuthenticationRequestParameters() {
        }

        private static void a(String str, String str2, String str3, int i, char c, Object[] objArr) throws Throwable {
            char[] charArray;
            char[] charArray2;
            int i2 = $10;
            $11 = (i2 + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
            byte b = 2;
            if (str3 != null) {
                int i3 = i2 + 29;
                $11 = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    str3.toCharArray();
                    throw null;
                }
                charArray = str3.toCharArray();
            } else {
                charArray = str3;
            }
            char[] cArr = charArray;
            if (str2 != null) {
                charArray2 = str2.toCharArray();
                $10 = ($11 + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } else {
                charArray2 = str2;
            }
            char[] cArr2 = charArray2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            onCompletion oncompletion = new onCompletion();
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int length2 = charArray3.length;
            char[] cArr4 = new char[length2];
            System.arraycopy(cArr2, 0, cArr3, 0, length);
            System.arraycopy(charArray3, 0, cArr4, 0, length2);
            cArr3[0] = (char) (cArr3[0] ^ c);
            cArr4[2] = (char) (cArr4[2] + ((char) i));
            int length3 = cArr.length;
            char[] cArr5 = new char[length3];
            oncompletion.getDeviceData = 0;
            while (oncompletion.getDeviceData < length3) {
                try {
                    Object[] objArr2 = {oncompletion};
                    Object sDKTransactionID = ChallengeResult.getSDKTransactionID(874886523);
                    if (sDKTransactionID == null) {
                        sDKTransactionID = ChallengeResult.getDeviceData((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2069, (char) (44657 - (ViewConfiguration.getEdgeSlop() >> 16)), 32 - (Process.myPid() >> 22), -397560981, false, $$c(0, (short) 0, b), new Class[]{Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = {oncompletion};
                    Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(1806403515);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = ChallengeResult.getDeviceData((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3094, (char) (14367 - TextUtils.indexOf("", "", 0)), 18 - ExpandableListView.getPackedPositionGroup(0L), -1211924053, false, $$c(0, (short) 0, (byte) 1), new Class[]{Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    int i4 = cArr3[oncompletion.getDeviceData % 4] * 32718;
                    Object[] objArr4 = new Object[3];
                    objArr4[b] = Integer.valueOf(cArr4[iIntValue]);
                    objArr4[1] = Integer.valueOf(i4);
                    objArr4[0] = oncompletion;
                    Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(1695612280);
                    Class cls = Integer.TYPE;
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = ChallengeResult.getDeviceData(1428 - TextUtils.getTrimmedLength(""), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 30 - TextUtils.indexOf("", ""), -1183253656, false, $$c(0, (short) 0, (byte) 0), new Class[]{Object.class, cls, cls});
                    }
                    ((Method) sDKTransactionID3).invoke(null, objArr4);
                    Object[] objArr5 = {Integer.valueOf(cArr3[iIntValue2] * 32718), Integer.valueOf(cArr4[iIntValue])};
                    Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(814479823);
                    if (sDKTransactionID4 == null) {
                        sDKTransactionID4 = ChallengeResult.getDeviceData(2775 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (TextUtils.getCapsMode("", 0, 0) + 13060), 24 - TextUtils.indexOf((CharSequence) "", '0', 0), -320602145, false, $$c(0, (short) 0, (byte) 51), new Class[]{cls, cls});
                    }
                    cArr4[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                    cArr3[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                    int i5 = oncompletion.getDeviceData;
                    cArr5[i5] = (char) (((((long) (r2 ^ cArr[i5])) ^ (getSDKTransactionID ^ 1905653906042338631L)) ^ ((long) ((int) (((long) AuthenticationRequestParameters) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getSDKAppID) ^ 1905653906042338631L))));
                    oncompletion.getDeviceData = i5 + 1;
                    b = 2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            String str4 = new String(cArr5);
            $10 = ($11 + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
            objArr[0] = str4;
        }

        private static void b(String str, int[] iArr, int i, String str2, Object[] objArr) throws Throwable {
            int i2;
            String str3 = str2;
            $10 = ($11 + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
            Object bytes = str3;
            if (str3 != null) {
                bytes = str3.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            char[] charArray = str != null ? str.toCharArray() : str;
            ChallengeResultTimeout challengeResultTimeout = new ChallengeResultTimeout();
            char[] cArr = getSDKReferenceNumber;
            Class cls = Integer.TYPE;
            if (cArr != null) {
                int length = cArr.length;
                char[] cArr2 = new char[length];
                int i3 = 0;
                while (i3 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                        Object sDKTransactionID = ChallengeResult.getSDKTransactionID(887083134);
                        if (sDKTransactionID == null) {
                            sDKTransactionID = ChallengeResult.getDeviceData(2554 - ExpandableListView.getPackedPositionChild(0L), (char) (48598 - Gravity.getAbsoluteGravity(0, 0)), TextUtils.indexOf((CharSequence) "", '0', 0) + 32, -390605202, false, $$c(0, (short) 0, (byte) 8), new Class[]{cls});
                        }
                        cArr2[i3] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        i3++;
                        $11 = ($10 + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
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
            Object[] objArr3 = {Integer.valueOf(getDeviceData)};
            Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(-1144184369);
            if (sDKTransactionID2 == null) {
                sDKTransactionID2 = ChallengeResult.getDeviceData((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 147, (char) (1 - (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1))), 32 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
            }
            int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
            if (getMessageVersion) {
                int i4 = $10 + 53;
                $11 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i5 = i4 % 2;
                int length2 = bArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length2;
                char[] cArr3 = new char[length2];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i6 = challengeResultTimeout.getSDKAppID;
                    int i7 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i6 >= i7) {
                        objArr[0] = new String(cArr3);
                        return;
                    }
                    cArr3[i6] = (char) (cArr[bArr[(i7 - 1) - i6] + i] - iIntValue);
                    Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = ChallengeResult.getDeviceData(1698 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8), 29 - Gravity.getAbsoluteGravity(0, 0), -1620360563, false, $$c(0, (short) 0, (byte) $$a.length), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID3).invoke(null, objArr4);
                }
            } else if (BuildConfig) {
                int length3 = charArray.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                char[] cArr4 = new char[length3];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i8 = challengeResultTimeout.getSDKAppID;
                    int i9 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i8 >= i9) {
                        objArr[0] = new String(cArr4);
                        return;
                    }
                    cArr4[i8] = (char) (cArr[charArray[(i9 - 1) - i8] - i] - iIntValue);
                    Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID4 == null) {
                        sDKTransactionID4 = ChallengeResult.getDeviceData(TextUtils.getOffsetBefore("", 0) + 1697, (char) (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 29 - ExpandableListView.getPackedPositionType(0L), -1620360563, false, $$c(0, (short) 0, (byte) $$a.length), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID4).invoke(null, objArr5);
                }
            } else {
                int length4 = iArr.length;
                challengeResultTimeout.AuthenticationRequestParameters = length4;
                char[] cArr5 = new char[length4];
                challengeResultTimeout.getSDKAppID = 0;
                while (true) {
                    int i10 = challengeResultTimeout.getSDKAppID;
                    int i11 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i10 >= i11) {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                    int i12 = $11 + 25;
                    $10 = i12 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i12 % 2 != 0) {
                        cArr5[i10] = (char) (cArr[iArr[(i11 >>> 1) >> i10] % i] / iIntValue);
                        i2 = i10 - 1;
                    } else {
                        cArr5[i10] = (char) (cArr[iArr[(i11 - 1) - i10] - i] - iIntValue);
                        i2 = i10 + 1;
                    }
                    challengeResultTimeout.getSDKAppID = i2;
                }
            }
        }

        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1637)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:309)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] getSDKAppID(android.content.Context r31, int r32, int r33) {
            /*
                Method dump skipped, instruction units count: 1267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.m.BuildConfig.AuthenticationRequestParameters.getSDKAppID(android.content.Context, int, int):java.lang.Object[]");
        }

        public static void init$0() {
            $$a = new byte[]{88, -33, -84, -115};
            $$b = 59;
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }
}
