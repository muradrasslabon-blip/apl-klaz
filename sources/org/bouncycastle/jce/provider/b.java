package org.bouncycastle.jce.provider;

import androidx.camera.camera2.pipe.g1;
import com.confiant.android.sdk.t;
import java.security.AccessController;
import java.security.Provider;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import org.bouncycastle.asn1.n;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends Provider {
    public static final Logger b = Logger.getLogger(b.class.getName());
    public static final String c = "BouncyCastle Security Provider v1.81";
    public static final HashMap d;
    public static final Class e;
    public static final String[] f;
    public static final String[] g;
    public static final org.bouncycastle.crypto.b[] h;
    public static final String[] i;
    public static final String[] j;
    public static final String[] k;
    public static final String[] l;
    public static final String[] m;
    public final ConcurrentHashMap a;

    static {
        Class<?> clsLoadClass;
        new ThreadLocal();
        new ThreadLocal();
        new HashSet();
        new HashMap();
        d = new HashMap();
        int i2 = 0;
        try {
            ClassLoader classLoader = b.class.getClassLoader();
            clsLoadClass = classLoader != null ? classLoader.loadClass("java.security.cert.PKIXRevocationChecker") : (Class) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(i2, "java.security.cert.PKIXRevocationChecker"));
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        e = clsLoadClass;
        f = new String[]{"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
        g = new String[]{"SipHash", "SipHash128", "Poly1305"};
        h = new org.bouncycastle.crypto.b[]{new t("AES", false), new t("ARC4", false), new t("ARIA", false), new t("Blowfish", false), new t("Camellia", false), new t("CAST5", false), new t("CAST6", false), new t("ChaCha", false), new t("DES", false), new t("DESede", false), new t("GOST28147", false), new t("Grainv1", false), new t("Grain128", false), new t("HC128", false), new t("HC256", false), new t("IDEA", false), new t("Noekeon", false), new t("RC2", false), new t("RC5", false), new t("RC6", false), new t("Rijndael", false), new t("Salsa20", false), new t("SEED", false), new t("Serpent", false), new t("Shacal2", false), new t("Skipjack", false), new t("SM4", false), new t("TEA", false), new t("Twofish", false), new t("Threefish", false), new t("VMPC", false), new t("VMPCKSA3", false), new t("XTEA", false), new t("XSalsa20", false), new t("OpenSSLPBKDF", false), new t("DSTU7624", false), new t("GOST3412_2015", false), new t("Zuc", false)};
        i = new String[]{"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures", "NoSig"};
        j = new String[]{"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus", "Dilithium", "Falcon", "NTRU", "CONTEXT", "SLHDSA", "MLDSA", "MLKEM"};
        k = new String[]{"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};
        l = new String[]{"BC", "BCFKS", "PKCS12"};
        m = new String[]{"DRBG"};
    }

    public b() {
        super("BC", 1.81d, c);
        this.a = new ConcurrentHashMap();
        AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(4, this));
    }

    public static void c(n nVar, org.bouncycastle.jcajce.provider.util.a aVar) {
        HashMap map = d;
        synchronized (map) {
            map.put(nVar, aVar);
        }
    }

    public static void d(String str, String[] strArr) {
        for (int i2 = 0; i2 != strArr.length; i2++) {
            e(str, strArr[i2]);
        }
    }

    public static void e(String str, String str2) {
        Class<?> clsLoadClass;
        String strQ = g1.q(str, str2, "$Mappings");
        try {
            ClassLoader classLoader = b.class.getClassLoader();
            clsLoadClass = classLoader != null ? classLoader.loadClass(strQ) : (Class) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(0, strQ));
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        if (clsLoadClass == null) {
            return;
        }
        try {
            if (clsLoadClass.newInstance() != null) {
                throw new ClassCastException();
            }
            throw null;
        } catch (Exception e2) {
            throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e2);
        }
    }

    @Override // java.security.Provider
    public final Provider.Service getService(String str, String str2) {
        Provider.Service service;
        String strQ = g1.q(str, ".", f.c(str2));
        Provider.Service service2 = (Provider.Service) this.a.get(strQ);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.a.containsKey(strQ) ? AccessController.doPrivileged(new a(this, str, str2, strQ)) : this.a.get(strQ));
            } catch (Throwable th) {
                throw th;
            }
        }
        return service;
    }
}
