package atd.e;

import android.view.ViewConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int getDeviceData;
    public static final Charset getSDKAppID;
    private static long getSDKReferenceNumber;
    private static int getSDKTransactionID;

    private static String $$c(int i, short s, byte b) {
        byte[] bArr = $$a;
        int i2 = 99 - (i * 2);
        int i3 = b + 4;
        int i4 = s * 2;
        byte[] bArr2 = new byte[1 - i4];
        int i5 = 0 - i4;
        int i6 = -1;
        if (bArr == null) {
            i2 += i3;
            i3 = i3;
            bArr = bArr;
            i6 = -1;
        }
        while (true) {
            int i7 = i6 + 1;
            bArr2[i7] = (byte) i2;
            int i8 = i3 + 1;
            if (i7 == i5) {
                return new String(bArr2, 0);
            }
            byte[] bArr3 = bArr;
            i2 += bArr[i8];
            i3 = i8;
            bArr = bArr3;
            i6 = i7;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getDeviceData = 0;
        getSDKTransactionID = 1;
        getSDKReferenceNumber();
        Object[] objArr = new Object[1];
        a("\uf1fbဍ㈆呦癊", 57847 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr);
        getSDKAppID = Charset.forName(((String) objArr[0]).intern());
        getSDKTransactionID = (getDeviceData + 93) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0108, code lost:
    
        r24 = r9;
        r23 = r10;
        r4[r7] = (char) r5[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0112, code lost:
    
        r0 = new java.lang.Object[]{r3, r3};
        r2 = atd.e.ChallengeResult.getSDKTransactionID(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x011c, code lost:
    
        if (r2 != null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x011e, code lost:
    
        r2 = 3096 - (android.view.ViewConfiguration.getScrollFriction() > r23 ? 1 : (android.view.ViewConfiguration.getScrollFriction() == r23 ? 0 : -1));
        r3 = (char) (14366 - android.os.Process.getGidForName(""));
        r18 = android.text.TextUtils.lastIndexOf("", '0', 0) + 19;
        r4 = (byte) (atd.e.getSDKAppID.$$b & 3);
        r5 = (byte) (r4 - 1);
        r2 = atd.e.ChallengeResult.getDeviceData(r2, r3, r18, -1967239290, false, $$c(r4, r5, (byte) (r5 - 1)), new java.lang.Class[]{java.lang.Object.class, java.lang.Object.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0152, code lost:
    
        ((java.lang.reflect.Method) r2).invoke(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0157, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.String r23, int r24, java.lang.Object[] r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.getSDKAppID.a(java.lang.String, int, java.lang.Object[]):void");
    }

    public static void getSDKReferenceNumber() {
        getSDKReferenceNumber = 6401910712933869638L;
    }

    public static void init$0() {
        $$a = new byte[]{61, 123, 18, -31};
        $$b = 245;
    }
}
