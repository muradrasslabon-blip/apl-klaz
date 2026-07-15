package atd.aj;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char[] AuthenticationRequestParameters;
    private static int getSDKAppID;
    private static long getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r5, byte r6, short r7) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r6 = r6 * 3
            int r0 = 1 - r6
            byte[] r1 = atd.aj.getSDKTransactionID.$$a
            int r5 = 106 - r5
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r1[r7]
        L26:
            int r4 = -r4
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.aj.getSDKTransactionID.$$c(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        getSDKAppID = 1;
        AuthenticationRequestParameters = new char[]{19452, 12120, 33424, 26047, 55649, 48161, 6115};
        getSDKReferenceNumber = -1084112475972595535L;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r27, char r28, int r29, java.lang.Object[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.aj.getSDKTransactionID.a(int, char, int, java.lang.Object[]):void");
    }

    private static byte[] getSDKAppID(int i) {
        int i2 = getSDKAppID + 123;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        byte[] bArrArray = ByteBuffer.allocate(i2 % 2 != 0 ? 5 : 4).putInt(i).array();
        int i3 = getSDKAppID + 93;
        getSDKTransactionID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return bArrArray;
        }
        throw null;
    }

    public static byte[] getSDKReferenceNumber(byte[] bArr, int i, String str, String str2, String str3) throws Throwable {
        byte[] sDKAppID = getSDKAppID(1);
        byte[] sDKTransactionID = getSDKTransactionID(str);
        byte[] sDKTransactionID2 = getSDKTransactionID(str2);
        byte[] sDKTransactionID3 = getSDKTransactionID(str3);
        byte[] sDKAppID2 = getSDKAppID(i);
        byte[] bArr2 = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(sDKAppID);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(sDKTransactionID);
            byteArrayOutputStream.write(sDKTransactionID2);
            byteArrayOutputStream.write(sDKTransactionID3);
            byteArrayOutputStream.write(sDKAppID2);
            byteArrayOutputStream.write(bArr2);
            getSDKAppID = (getSDKTransactionID + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
            try {
                Object[] objArr = new Object[1];
                a(ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 49057), 7 - TextUtils.getOffsetBefore("", 0), objArr);
                MessageDigest messageDigest = MessageDigest.getInstance(((String) objArr[0]).intern());
                int i2 = (getSDKAppID + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKTransactionID = i2;
                getSDKAppID = (i2 + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
                messageDigest.update(byteArrayOutputStream.toByteArray());
                byte[] bArrCopyOf = Arrays.copyOf(messageDigest.digest(), i / 8);
                getSDKAppID = (getSDKTransactionID + FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return bArrCopyOf;
            } catch (NoSuchAlgorithmException unused) {
                throw atd.aa.getSDKReferenceNumber.CRYPTO_FAILURE.AuthenticationRequestParameters();
            }
        } catch (IOException unused2) {
            throw atd.aa.getSDKReferenceNumber.CRYPTO_FAILURE.AuthenticationRequestParameters();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] getSDKTransactionID(java.lang.String r3) {
        /*
            int r0 = atd.aj.getSDKTransactionID.getSDKTransactionID
            int r1 = r0 + 125
            int r2 = r1 % 128
            atd.aj.getSDKTransactionID.getSDKAppID = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L13
            r1 = 16
            int r1 = r1 / 0
            if (r3 == 0) goto L1c
            goto L15
        L13:
            if (r3 == 0) goto L1c
        L15:
            int r0 = r0 + 65
            int r0 = r0 % 128
            atd.aj.getSDKTransactionID.getSDKAppID = r0
            goto L24
        L1c:
            int r2 = r2 + 103
            int r2 = r2 % 128
            atd.aj.getSDKTransactionID.getSDKTransactionID = r2
            java.lang.String r3 = ""
        L24:
            int r0 = r3.length()
            int r0 = r0 + 4
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            int r1 = r3.length()
            java.nio.ByteBuffer r0 = r0.putInt(r1)
            java.nio.charset.Charset r1 = atd.e.getSDKAppID.getSDKAppID
            byte[] r3 = r3.getBytes(r1)
            java.nio.ByteBuffer r3 = r0.put(r3)
            byte[] r3 = r3.array()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.aj.getSDKTransactionID.getSDKTransactionID(java.lang.String):byte[]");
    }

    public static void init$0() {
        $$a = new byte[]{88, -124, -103, 69};
        $$b = 226;
    }
}
