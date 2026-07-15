package atd.w;

import android.app.Application;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultError extends InitializeResultSuccess {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static int ChallengeResult;
    private static boolean getDeviceData;
    private static int getMessageVersion;
    private static boolean getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char[] getSDKTransactionID;
    private final Application getSDKReferenceNumber;

    private static String $$d(byte b, short s, int i) {
        int i2 = (s * 3) + 4;
        byte[] bArr = $$a;
        int i3 = i * 3;
        int i4 = (b * 4) + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
        byte[] bArr2 = new byte[i3 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2++;
            i4 = i2 + (-i3);
        }
        while (true) {
            int i6 = i2;
            int i7 = i4;
            i5++;
            bArr2[i5] = (byte) i7;
            if (i5 == i3) {
                return new String(bArr2, 0);
            }
            i2 = i6 + 1;
            i4 = i7 + (-bArr[i6]);
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        BuildConfig = 0;
        ChallengeResult = 1;
        getSDKEphemeralPublicKey = 0;
        getMessageVersion = 1;
        getSDKTransactionID();
        TypedValue.complexToFloat(0);
        new getDeviceData((byte) 0);
        int i = BuildConfig + 43;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ChallengeResultError(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
        this.getSDKReferenceNumber = application;
    }

    private static String AuthenticationRequestParameters(TelephonyManager telephonyManager) {
        getSDKEphemeralPublicKey = (getMessageVersion + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String line1Number = telephonyManager.getLine1Number();
        int i = getMessageVersion + 33;
        getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 87 / 0;
        }
        return line1Number;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        r2 = atd.w.ChallengeResultError.getMessageVersion + 45;
        atd.w.ChallengeResultError.getSDKEphemeralPublicKey = r2 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if ((r2 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r2 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        r2 = r3.getPhoneNumber(r2.getSubscriptionId());
        atd.w.ChallengeResultError.getSDKEphemeralPublicKey = (atd.w.ChallengeResultError.getMessageVersion + 63) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String a_(android.telephony.SubscriptionManager r3) {
        /*
            r2 = this;
            int r0 = atd.w.ChallengeResultError.getSDKEphemeralPublicKey
            int r0 = r0 + 87
            int r1 = r0 % 128
            atd.w.ChallengeResultError.getMessageVersion = r1
            int r0 = r0 % 2
            android.telephony.TelephonyManager r2 = r2.ChallengeResult()
            if (r0 != 0) goto L17
            r0 = 9
            int r0 = r0 / 0
            if (r2 == 0) goto L2a
            goto L19
        L17:
            if (r2 == 0) goto L2a
        L19:
            int r2 = r2.getSubscriptionId()
            java.lang.String r2 = r3.getPhoneNumber(r2)
            int r3 = atd.w.ChallengeResultError.getMessageVersion
            int r3 = r3 + 63
            int r3 = r3 % 128
            atd.w.ChallengeResultError.getSDKEphemeralPublicKey = r3
            return r2
        L2a:
            int r2 = atd.w.ChallengeResultError.getMessageVersion
            int r2 = r2 + 45
            int r3 = r2 % 128
            atd.w.ChallengeResultError.getSDKEphemeralPublicKey = r3
            int r2 = r2 % 2
            r3 = 0
            if (r2 != 0) goto L38
            return r3
        L38:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.w.ChallengeResultError.a_(android.telephony.SubscriptionManager):java.lang.String");
    }

    private static void b(String str, int[] iArr, int i, String str2, Object[] objArr) throws Throwable {
        long j;
        String str3 = str2;
        int i2 = $10 + 99;
        $11 = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object bytes = str3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        atd.bb.ChallengeResultTimeout challengeResultTimeout = new atd.bb.ChallengeResultTimeout();
        char[] cArr = getSDKTransactionID;
        Class cls = Integer.TYPE;
        long j2 = 0;
        int i3 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i4])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(887083134);
                    if (sDKTransactionID == null) {
                        j = j2;
                        byte b = (byte) ($$b - 5);
                        byte b2 = b;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(Color.argb(i3, i3, i3, i3) + 2555, (char) (48599 - (SystemClock.elapsedRealtimeNanos() > j2 ? 1 : (SystemClock.elapsedRealtimeNanos() == j2 ? 0 : -1))), (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 31, -390605202, false, $$d(b, b2, b2), new Class[]{cls});
                    } else {
                        j = j2;
                    }
                    cArr2[i4] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i4++;
                    j2 = j;
                    i3 = 0;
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
        long j3 = j2;
        Object[] objArr3 = {Integer.valueOf(AuthenticationRequestParameters)};
        Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1144184369);
        if (sDKTransactionID2 == null) {
            sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getTouchSlop() >> 8) + 147, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > j3 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == j3 ? 0 : -1))), 32 - (ViewConfiguration.getWindowTouchSlop() >> 8), 1738876895, false, ApsMetricsDataMap.APSMETRICS_FIELD_TIMESTAMP, new Class[]{cls});
        }
        int iIntValue = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
        if (getSDKAppID) {
            int length2 = bArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length2;
            char[] cArr3 = new char[length2];
            challengeResultTimeout.getSDKAppID = 0;
            while (true) {
                int i5 = challengeResultTimeout.getSDKAppID;
                int i6 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i5 >= i6) {
                    objArr[0] = new String(cArr3);
                    return;
                }
                cArr3[i5] = (char) (cArr[bArr[(i6 - 1) - i5] + i] - iIntValue);
                Object[] objArr4 = {challengeResultTimeout, challengeResultTimeout};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                if (sDKTransactionID3 == null) {
                    byte b3 = (byte) ($$b - 4);
                    byte b4 = (byte) (b3 - 1);
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(TextUtils.lastIndexOf("", '0') + 1698, (char) ((-1) - ImageFormat.getBitsPerPixel(0)), 29 - Color.argb(0, 0, 0, 0), -1620360563, false, $$d(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
            }
        } else {
            if (getDeviceData) {
                int length3 = charArray.length;
                challengeResultTimeout.AuthenticationRequestParameters = length3;
                char[] cArr4 = new char[length3];
                challengeResultTimeout.getSDKAppID = 0;
                $10 = ($11 + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
                while (true) {
                    int i7 = challengeResultTimeout.getSDKAppID;
                    int i8 = challengeResultTimeout.AuthenticationRequestParameters;
                    if (i7 >= i8) {
                        break;
                    }
                    cArr4[i7] = (char) (cArr[charArray[(i8 - 1) - i7] - i] - iIntValue);
                    Object[] objArr5 = {challengeResultTimeout, challengeResultTimeout};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1124287645);
                    if (sDKTransactionID4 == null) {
                        byte b5 = (byte) ($$b - 4);
                        byte b6 = (byte) (b5 - 1);
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1697 - (ViewConfiguration.getTouchSlop() >> 8), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 29, -1620360563, false, $$d(b5, b6, b6), new Class[]{Object.class, Object.class});
                    }
                    ((Method) sDKTransactionID4).invoke(null, objArr5);
                }
                String str4 = new String(cArr4);
                int i9 = $11 + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                $10 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i9 % 2 != 0) {
                    throw null;
                }
                objArr[0] = str4;
                return;
            }
            int i10 = 0;
            int length4 = iArr.length;
            challengeResultTimeout.AuthenticationRequestParameters = length4;
            char[] cArr5 = new char[length4];
            while (true) {
                challengeResultTimeout.getSDKAppID = i10;
                int i11 = challengeResultTimeout.getSDKAppID;
                int i12 = challengeResultTimeout.AuthenticationRequestParameters;
                if (i11 >= i12) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i13 = $11 + 57;
                $10 = i13 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i13 % 2 != 0) {
                    cArr5[i11] = (char) (cArr[iArr[i12 / i11] * i] / iIntValue);
                } else {
                    cArr5[i11] = (char) (cArr[iArr[(i12 - 1) - i11] - i] - iIntValue);
                }
                i10 = i11 + 1;
            }
        }
    }

    private static SubscriptionManager b_(Application application) throws Throwable {
        Object[] objArr = new Object[1];
        b(null, null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 126, "\u0082\u008d\u008f\u0090\u008e\u0082\u008a\u0089\u0087\u0086\u008f\u0081\u0084\u008f\u008e\u008d\u008a\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0082\u0083\u0082\u0081", objArr);
        Object systemService = application.getSystemService(((String) objArr[0]).intern());
        if (!(systemService instanceof SubscriptionManager)) {
            int i = getSDKEphemeralPublicKey + 87;
            getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i2 = getSDKEphemeralPublicKey + 91;
        getMessageVersion = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        SubscriptionManager subscriptionManager = (SubscriptionManager) systemService;
        if (i2 % 2 == 0) {
            int i3 = 57 / 0;
        }
        return subscriptionManager;
    }

    private final boolean getSDKAppID() throws Throwable {
        if (Build.VERSION.SDK_INT <= 29) {
            int i = getSDKEphemeralPublicKey + 63;
            getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                getSDKEphemeralPublicKey();
                throw null;
            }
            if (getSDKEphemeralPublicKey()) {
                return true;
            }
        }
        if (ChallengeResultCompleted()) {
            return true;
        }
        getMessageVersion = (getSDKEphemeralPublicKey + 119) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getAdditionalDetails();
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = new char[]{21780, 21733, 21740, 21776, 21736, 21779, 21778, 21785, 21731, 21783, 21781, 21734, 21735, 21782, 21737, 21786, 21697, 21712, 21717};
        AuthenticationRequestParameters = 1286296704;
        getDeviceData = true;
        getSDKAppID = true;
    }

    public static void init$0() {
        $$a = new byte[]{40, 31, 100, 78};
        $$b = 5;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        String strAuthenticationRequestParameters;
        String str = null;
        if (Build.VERSION.SDK_INT < 33) {
            getSDKEphemeralPublicKey = (getMessageVersion + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (!getSDKAppID() && !ChallengeResultCancelled()) {
                DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
                int i = getMessageVersion + 67;
                getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 == 0) {
                    return failure;
                }
                throw null;
            }
            TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
            if (telephonyManagerChallengeResult == null || (strAuthenticationRequestParameters = AuthenticationRequestParameters(telephonyManagerChallengeResult)) == null) {
                return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            }
            int i2 = getSDKEphemeralPublicKey + 95;
            getMessageVersion = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 != 0) {
                return DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(strAuthenticationRequestParameters));
            }
            DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(strAuthenticationRequestParameters));
            throw null;
        }
        if (!getTransactionStatus() && !getAdditionalDetails() && !ChallengeResultCancelled()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        SubscriptionManager subscriptionManagerB_ = b_(this.getSDKReferenceNumber);
        if (subscriptionManagerB_ != null) {
            int i3 = getMessageVersion + 21;
            getSDKEphemeralPublicKey = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i3 % 2 != 0) {
                a_(subscriptionManagerB_);
                throw null;
            }
            String strA_ = a_(subscriptionManagerB_);
            if (strA_ != null) {
                if (strA_.length() > 0) {
                    getSDKEphemeralPublicKey = (getMessageVersion + 9) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    str = strA_;
                }
                if (str != null) {
                    return DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(str));
                }
            }
        }
        return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeResultError(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
