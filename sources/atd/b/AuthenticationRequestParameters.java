package atd.b;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends getDeviceData<String> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int getDeviceData;
    private static long getSDKAppID;
    private static int getSDKReferenceNumber;
    private static char[] getSDKTransactionID;

    private static String $$c(int i, int i2, short s) {
        byte[] bArr = $$a;
        int i3 = i2 * 2;
        int i4 = (i * 4) + 4;
        int i5 = 106 - s;
        byte[] bArr2 = new byte[1 - i3];
        int i6 = 0 - i3;
        int i7 = -1;
        if (bArr == null) {
            i5 = i4 + i6;
            i4++;
            bArr = bArr;
            i7 = -1;
        }
        while (true) {
            int i8 = i7 + 1;
            bArr2[i8] = (byte) i5;
            if (i8 == i6) {
                return new String(bArr2, 0);
            }
            int i9 = i5;
            byte[] bArr3 = bArr;
            i5 = bArr[i4] + i9;
            i4++;
            bArr = bArr3;
            i7 = i8;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKReferenceNumber = 0;
        getDeviceData = 1;
        getSDKTransactionID = new char[]{62573, 3825, 321, 7079, 7742, 4248, 11242, 11848, 8403, 15113, 15804, 12350, 19286, 19937, 16429, 23203, 23839, 20556, 27390, 27983, 26544, 31252};
        getSDKAppID = -4960437341559255399L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthenticationRequestParameters(String str) throws Throwable {
        Object[] objArr = new Object[1];
        a(Color.argb(0, 0, 0, 0), (char) Color.argb(0, 0, 0, 0), 23 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr);
        super(((String) objArr[0]).intern(), str);
    }

    private static boolean AuthenticationRequestParameters(String str) {
        int i = getDeviceData + 29;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            TextUtils.isEmpty(str);
            throw null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i2 = getSDKReferenceNumber + 69;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return true;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0268  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r29, char r30, int r31, java.lang.Object[] r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.b.AuthenticationRequestParameters.a(int, char, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{36, 103, 52, 113};
        $$b = 149;
    }

    @Override // atd.b.getDeviceData
    public final /* synthetic */ boolean getSDKReferenceNumber(String str) {
        getSDKReferenceNumber = (getDeviceData + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
        boolean zAuthenticationRequestParameters = AuthenticationRequestParameters(str);
        int i = getSDKReferenceNumber + 17;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return zAuthenticationRequestParameters;
        }
        throw null;
    }
}
