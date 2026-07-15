package atd.h;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import atd.am.getSDKEphemeralPublicKey;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getMessageVersion {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ getMessageVersion[] $VALUES;
    private static int AuthenticationRequestParameters;
    private static int BuildConfig;
    private static String INVALID_TRANS_STATUS_MSG;
    private static getMessageVersion N;
    public static final getMessageVersion Y;
    private static long getDeviceData;
    private static int getSDKAppID;
    private static char[] getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final String mValue;

    private static String $$c(short s, int i, byte b) {
        int i2 = s + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
        int i3 = b * 2;
        byte[] bArr = $$a;
        int i4 = i + 4;
        byte[] bArr2 = new byte[i3 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2 += i4;
            i4 = i4;
            bArr = bArr;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            int i7 = i4 + 1;
            bArr2[i6] = (byte) i2;
            if (i6 == i3) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i2 += bArr[i7];
            i4 = i7;
            bArr = bArr3;
            i5 = i6;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        BuildConfig = 1;
        getSDKTransactionID = 0;
        AuthenticationRequestParameters = 1;
        getSDKReferenceNumber();
        ViewConfiguration.getScrollBarFadeDuration();
        Color.rgb(0, 0, 0);
        ViewConfiguration.getPressedStateDuration();
        Object[] objArr = new Object[1];
        a(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 28, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 9477), 1 - (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        a(26 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (9479 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 1 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), objArr2);
        Y = new getMessageVersion(strIntern, 0, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        a((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 27, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 51199), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1, objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        a((ViewConfiguration.getFadingEdgeLength() >> 16) + 28, (char) (TextUtils.lastIndexOf("", '0') + 51200), (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 1, objArr4);
        N = new getMessageVersion(strIntern2, 1, ((String) objArr4[0]).intern());
        $VALUES = getDeviceData();
        getSDKAppID = (BuildConfig + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getMessageVersion(String str, int i, String str2) {
        this.mValue = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r30, char r31, int r32, java.lang.Object[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 751
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.h.getMessageVersion.a(int, char, int, java.lang.Object[]):void");
    }

    private static /* synthetic */ getMessageVersion[] getDeviceData() {
        getMessageVersion[] getmessageversionArr;
        int i = getSDKTransactionID;
        int i2 = i + 23;
        AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            getmessageversionArr = new getMessageVersion[2];
            getmessageversionArr[0] = Y;
            getmessageversionArr[0] = N;
        } else {
            getmessageversionArr = new getMessageVersion[]{Y, N};
        }
        AuthenticationRequestParameters = (i + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getmessageversionArr;
    }

    public static getMessageVersion getSDKReferenceNumber(String str) throws Throwable {
        if (str == null || str.isEmpty()) {
            int i = AuthenticationRequestParameters + 25;
            getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                int i2 = 23 / 0;
            }
            return null;
        }
        getMessageVersion[] getmessageversionArrValues = values();
        AuthenticationRequestParameters = (getSDKTransactionID + 23) % UserVerificationMethods.USER_VERIFY_PATTERN;
        for (getMessageVersion getmessageversion : getmessageversionArrValues) {
            AuthenticationRequestParameters = (getSDKTransactionID + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (str.equalsIgnoreCase(getmessageversion.mValue)) {
                int i3 = AuthenticationRequestParameters + 77;
                getSDKTransactionID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    return getmessageversion;
                }
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        a(ViewConfiguration.getScrollBarSize() >> 8, (char) (42001 - Color.alpha(0)), Process.getGidForName("") + 28, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(str);
        throw new atd.ac.getSDKAppID(sb.toString(), getSDKReferenceNumber.DATA_ELEMENT_INVALID_FORMAT, getSDKEphemeralPublicKey.INVALID_TRANSACTION_STATUS);
    }

    public static void init$0() {
        $$a = new byte[]{57, -81, -39, 15};
        $$b = 89;
    }

    public static getMessageVersion valueOf(String str) {
        getSDKTransactionID = (AuthenticationRequestParameters + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getMessageVersion getmessageversion = (getMessageVersion) Enum.valueOf(getMessageVersion.class, str);
        AuthenticationRequestParameters = (getSDKTransactionID + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getmessageversion;
    }

    public static getMessageVersion[] values() throws CloneNotSupportedException {
        int i = getSDKTransactionID + 61;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return (getMessageVersion[]) $VALUES.clone();
        }
        $VALUES.clone();
        throw null;
    }

    public final String getSDKAppID() {
        int i = (AuthenticationRequestParameters + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKTransactionID = i;
        String str = this.mValue;
        AuthenticationRequestParameters = (i + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return str;
    }

    public static void getSDKReferenceNumber() {
        getSDKReferenceNumber = new char[]{20566, 62981, 7297, 41762, 51619, 4146, 46787, 56595, 25547, 35449, 53494, 30349, 40220, 9128, 18995, 37042, 14123, 24030, 58436, 2723, 20857, 63482, 7563, 41990, 51866, 4465, 47095, 53585, 13247};
        getDeviceData = -7792092440773569926L;
    }
}
