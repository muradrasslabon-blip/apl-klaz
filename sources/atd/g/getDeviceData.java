package atd.g;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import io.ktor.http.g0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = null;
    private static final /* synthetic */ getDeviceData[] $VALUES;
    private static int AuthenticationRequestParameters;
    public static final getDeviceData V1_6;
    public static final getDeviceData V1_7;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final String version;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, byte r7, int r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 98
            int r7 = r7 * 3
            int r0 = r7 + 1
            int r6 = r6 + 4
            byte[] r1 = atd.g.getDeviceData.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r6
            goto L2e
        L16:
            r3 = r2
        L17:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2e:
            int r6 = r6 + r1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.g.getDeviceData.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        getSDKReferenceNumber = 1;
        getDeviceData = 0;
        getSDKTransactionID = 1;
        getSDKAppID();
        Object[] objArr = new Object[1];
        a(false, (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 183, "￪\u0018\uffef\u000f", (ViewConfiguration.getWindowTouchSlop() >> 8) + 3, TextUtils.getOffsetAfter("", 0) + 4, objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        a(false, Process.getGidForName("") + 162, "\u0005\u0000�", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 3 - (Process.myPid() >> 22), objArr2);
        V1_6 = new getDeviceData(strIntern, 0, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        a(false, 183 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\ufff0\u000f￪\u0018", TextUtils.indexOf("", "") + 1, (ViewConfiguration.getPressedStateDuration() >> 16) + 4, objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        a(false, 162 - (ViewConfiguration.getPressedStateDuration() >> 16), "\u0005\uffff￼", View.resolveSize(0, 0) + 1, 3 - TextUtils.indexOf("", ""), objArr4);
        V1_7 = new getDeviceData(strIntern2, 1, ((String) objArr4[0]).intern());
        getDeviceData[] getdevicedataArrAuthenticationRequestParameters = AuthenticationRequestParameters();
        $VALUES = getdevicedataArrAuthenticationRequestParameters;
        g0.d(getdevicedataArrAuthenticationRequestParameters);
        getSDKReferenceNumber = (getSDKAppID + 89) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getDeviceData(String str, int i, String str2) {
        this.version = str2;
    }

    private static final /* synthetic */ getDeviceData[] AuthenticationRequestParameters() {
        getDeviceData[] getdevicedataArr;
        int i = getSDKTransactionID;
        int i2 = i + 37;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            getdevicedataArr = new getDeviceData[2];
            getdevicedataArr[0] = V1_6;
            getdevicedataArr[0] = V1_7;
        } else {
            getdevicedataArr = new getDeviceData[]{V1_6, V1_7};
        }
        getDeviceData = (i + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getdevicedataArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(boolean r24, int r25, java.lang.String r26, int r27, int r28, java.lang.Object[] r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.g.getDeviceData.a(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
    }

    public static void getSDKAppID() {
        AuthenticationRequestParameters = 711855287;
    }

    public static void init$0() {
        $$a = new byte[]{48, -109, -115, -11};
        $$b = 116;
    }

    public static getDeviceData valueOf(String str) {
        int i = getSDKTransactionID + 113;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            Enum.valueOf(getDeviceData.class, str);
            throw null;
        }
        getDeviceData getdevicedata = (getDeviceData) Enum.valueOf(getDeviceData.class, str);
        int i2 = getDeviceData + 83;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return getdevicedata;
        }
        throw null;
    }

    public static getDeviceData[] values() {
        getDeviceData[] getdevicedataArr;
        int i = getSDKTransactionID + 27;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            getdevicedataArr = (getDeviceData[]) $VALUES.clone();
            int i2 = 92 / 0;
        } else {
            getdevicedataArr = (getDeviceData[]) $VALUES.clone();
        }
        int i3 = getDeviceData + 43;
        getSDKTransactionID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
        return getdevicedataArr;
    }

    public final String getSDKReferenceNumber() {
        int i = (getDeviceData + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKTransactionID = i;
        String str = this.version;
        int i2 = i + 63;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
