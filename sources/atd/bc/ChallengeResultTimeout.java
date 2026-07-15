package atd.bc;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.room.coroutines.f;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultTimeout {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, byte r8) {
        /*
            int r7 = r7 + 5
            int r8 = r8 * 4
            int r0 = r8 + 1
            int r6 = r6 * 2
            int r6 = r6 + 98
            byte[] r1 = atd.bc.ChallengeResultTimeout.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2b
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r7 = r7 + 1
            r3 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r3
            r3 = r5
        L2b:
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.ChallengeResultTimeout.$$e(short, byte, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        getSDKAppID = 0;
        getSDKReferenceNumber = 1;
        getDeviceData = 711855340;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 6
            int r8 = r8 + 97
            int r7 = r7 * 15
            int r0 = 26 - r7
            byte[] r1 = atd.bc.ChallengeResultTimeout.$$a
            byte[] r0 = new byte[r0]
            int r7 = 25 - r7
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r6
            goto L33
        L17:
            r3 = r8
            r8 = r6
            r6 = r3
            r3 = r2
        L1b:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            int r3 = r3 + 1
            int r8 = r8 + 1
            r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L33:
            int r6 = r6 + r8
            int r6 = r6 + (-5)
            r8 = r1
            r1 = r3
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.ChallengeResultTimeout.a(int, byte, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(boolean r32, int r33, java.lang.String r34, int r35, int r36, java.lang.Object[] r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.ChallengeResultTimeout.b(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
    }

    private static void getSDKTransactionID() throws Throwable {
        getSDKAppID = (getSDKReferenceNumber + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
        byte[] bArr = $$a;
        byte b = bArr[28];
        byte b2 = (byte) (b - 1);
        byte b3 = b;
        Object[] objArr = new Object[1];
        a(b2, b3, b3, objArr);
        f.w(null, (String) objArr[0], "AuthenticationRequestParameters");
        getSDKAppID = (getSDKReferenceNumber + 19) % UserVerificationMethods.USER_VERIFY_PATTERN;
        try {
            byte b4 = bArr[28];
            byte b5 = (byte) (b4 - 1);
            byte b6 = b4;
            Object[] objArr2 = new Object[1];
            a(b5, b6, b6, objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            byte b7 = bArr[4];
            byte b8 = (byte) ($$b & 1);
            Object[] objArr3 = new Object[1];
            a(b7, b8, b8, objArr3);
            Method method = cls.getMethod((String) objArr3[0], null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            Object[] objArr4 = {atd.as.BuildConfig.class.getField("getDeviceData").get(null)};
            Object[] objArr5 = new Object[1];
            b(true, (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 141, "\u0001\u0001\ufffe", 3 - (ViewConfiguration.getTapTimeout() >> 16), 2 - TextUtils.indexOf((CharSequence) "", '0', 0), objArr5);
            Method method2 = Set.class.getMethod(((String) objArr5[0]).intern(), Object.class);
            method2.setAccessible(true);
            int i = getSDKReferenceNumber + 125;
            getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                throw null;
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
        $$a = new byte[]{63, -107, 81, -105, 24, -11, -49, 56, 22, -63, 62, 3, 20, -28, -10, 12, 14, 35, -12, 18, 10, -13, 7, 22, -6, 11, 4, -32, 0, 3, 20, -28, -10, 12, -5, 52, 5, -34, 0};
        $$b = 191;
    }

    public static void init$1() {
        $$c = new byte[]{0, -128, -126, 96, -85};
        $$d = 221;
    }

    public static final void getSDKTransactionID(X509Certificate x509Certificate) {
        if (x509Certificate == null) {
            return;
        }
        try {
            byte[] encoded = x509Certificate.getEncoded();
            if (encoded != null) {
                Arrays.fill(encoded, (byte) 0);
                getSDKAppID = (getSDKReferenceNumber + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }
        } catch (CertificateEncodingException unused) {
        }
        try {
            byte[] tBSCertificate = x509Certificate.getTBSCertificate();
            if (tBSCertificate != null) {
                Arrays.fill(tBSCertificate, (byte) 0);
            }
        } catch (CertificateEncodingException unused2) {
        }
        byte[] signature = x509Certificate.getSignature();
        if (signature != null) {
            Arrays.fill(signature, (byte) 0);
        }
        byte[] sigAlgParams = x509Certificate.getSigAlgParams();
        if (sigAlgParams != null) {
            int i = getSDKAppID + 125;
            getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                Arrays.fill(sigAlgParams, (byte) 1);
            } else {
                Arrays.fill(sigAlgParams, (byte) 0);
            }
        } else {
            getSDKReferenceNumber = (getSDKAppID + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (keyUsage != null) {
            Arrays.fill(keyUsage, false);
        }
        boolean[] issuerUniqueID = x509Certificate.getIssuerUniqueID();
        if (issuerUniqueID != null) {
            int i2 = getSDKAppID + 37;
            getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i3 = i2 % 2;
            Arrays.fill(issuerUniqueID, false);
        }
        boolean[] subjectUniqueID = x509Certificate.getSubjectUniqueID();
        if (subjectUniqueID != null) {
            Arrays.fill(subjectUniqueID, false);
        }
    }
}
