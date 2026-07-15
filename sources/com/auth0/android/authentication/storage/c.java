package com.auth0.android.authentication.storage;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.amazon.aps.shared.analytics.APSEvent;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import ebk.Main;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.MGF1ParameterSpec;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final OAEPParameterSpec f = new OAEPParameterSpec("SHA-1", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final com.google.firebase.platforminfo.c e;

    public c(Main main, com.google.firebase.platforminfo.c cVar) {
        if (TextUtils.isEmpty("com.auth0.key")) {
            com.google.gson.internal.b.n("RSA and AES Key alias must be valid.");
            throw null;
        }
        this.a = "com.auth0.key";
        this.b = "com.auth0.key_iv";
        this.c = main.getPackageName() + ".com.auth0.key";
        this.d = main.getPackageName() + ".com.auth0.key_iv";
        this.e = cVar;
    }

    public static byte[] e(byte[] bArr, Cipher cipher, SecretKeySpec secretKeySpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        int i = bArr[1] & 255;
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 2, bArr2, 0, i);
        int i2 = i + 2;
        int length = bArr.length - i2;
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
        return cipher.doFinal(bArr, i2, length);
    }

    public static KeyStore.PrivateKeyEntry k(KeyStore keyStore, String str) throws KeyStoreException {
        if (Build.VERSION.SDK_INT < 28) {
            return (KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null);
        }
        PrivateKey privateKey = (PrivateKey) keyStore.getKey(str, null);
        if (privateKey == null) {
            return (KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null);
        }
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate == null) {
            return null;
        }
        return new KeyStore.PrivateKeyEntry(privateKey, new Certificate[]{certificate});
    }

    public static boolean m(byte[] bArr) {
        int i;
        if (bArr != null && bArr.length >= 2 && bArr[0] == 1 && ((i = bArr[1] & 255) == 12 || i == 16)) {
            if (bArr.length >= i + 19) {
                return true;
            }
        }
        return false;
    }

    public final byte[] a(byte[] bArr) {
        try {
            PrivateKey privateKey = l().getPrivateKey();
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            cipher.init(2, privateKey, f);
            return cipher.doFinal(bArr);
        } catch (IllegalArgumentException e) {
            e = e;
            this.f();
            throw new CryptoException("The RSA encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't decrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        } catch (InvalidKeyException e3) {
            e = e3;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't decrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't decrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        } catch (ProviderException e5) {
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "RSA key padding mismatch detected (Android 12+ Keystore2).", e5);
            this.f();
            throw new CryptoException("The RSA key's padding mode is incompatible with the current cipher.", e5);
        } catch (BadPaddingException e6) {
            e = e6;
            this.f();
            throw new CryptoException("The RSA encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (IllegalBlockSizeException e7) {
            e = e7;
            this.f();
            throw new CryptoException("The RSA encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (NoSuchPaddingException e8) {
            e = e8;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't decrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        }
    }

    public final byte[] b(byte[] bArr) {
        try {
            Certificate certificate = l().getCertificate();
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            cipher.init(1, certificate.getPublicKey(), f);
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e) {
            e = e;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't encrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        } catch (InvalidKeyException e2) {
            e = e2;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't encrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e3) {
            e = e3;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't encrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        } catch (ProviderException e4) {
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "RSA key padding mismatch detected (Android 12+ Keystore2).", e4);
            this.f();
            throw new CryptoException("The RSA key's padding mode is incompatible with the current cipher.", e4);
        } catch (BadPaddingException e5) {
            e = e5;
            this.f();
            throw new CryptoException("The RSA decrypted input is invalid.", e);
        } catch (IllegalBlockSizeException e6) {
            e = e6;
            this.f();
            throw new CryptoException("The RSA decrypted input is invalid.", e);
        } catch (NoSuchPaddingException e7) {
            e = e7;
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't encrypt input using a RSA Key.", e);
            throw new IncompatibleDeviceException(e);
        }
    }

    public final byte[] c(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(j(), "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NOPADDING");
            return m(bArr) ? e(bArr, cipher, secretKeySpec) : d(bArr, cipher, secretKeySpec);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Error while decrypting the input.", e);
            throw new IncompatibleDeviceException(e);
        } catch (BadPaddingException | IllegalBlockSizeException e2) {
            throw new CryptoException("The AES encrypted input is corrupted and cannot be recovered. Please discard it.", e2);
        }
    }

    public final byte[] d(byte[] bArr, Cipher cipher, SecretKeySpec secretKeySpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str = this.d;
        com.google.firebase.platforminfo.c cVar = this.e;
        String strY = cVar.y(str);
        if (TextUtils.isEmpty(strY)) {
            strY = cVar.y(this.b);
            if (TextUtils.isEmpty(strY)) {
                throw new CryptoException("The encryption keys changed recently. You need to re-encrypt something first.", null);
            }
        }
        cipher.init(2, secretKeySpec, new IvParameterSpec(Base64.decode(strY, 0)));
        return cipher.doFinal(bArr);
    }

    public final void f() {
        String str = this.c;
        com.google.firebase.platforminfo.c cVar = this.e;
        cVar.x(str);
        cVar.x(this.d);
        cVar.x(this.a);
        cVar.x(this.b);
    }

    public final void g() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(this.c);
            keyStore.deleteEntry(this.a);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Failed to remove the RSA KeyEntry from the Android KeyStore.", e);
        }
    }

    public final byte[] h(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(j(), "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NOPADDING");
            cipher.init(1, secretKeySpec);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            byte[] bArr2 = new byte[iv.length + 2 + bArrDoFinal.length];
            bArr2[0] = 1;
            bArr2[1] = (byte) iv.length;
            System.arraycopy(iv, 0, bArr2, 2, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr2, iv.length + 2, bArrDoFinal.length);
            return bArr2;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Error while encrypting the input.", e);
            throw new IncompatibleDeviceException(e);
        } catch (BadPaddingException | IllegalBlockSizeException e2) {
            throw new CryptoException("The AES decrypted input is invalid.", e2);
        }
    }

    public final KeyStore.PrivateKeyEntry i(KeyStore keyStore) {
        String str = this.c;
        if (keyStore.containsAlias(str)) {
            return k(keyStore, str);
        }
        String str2 = this.a;
        if (keyStore.containsAlias(str2)) {
            return k(keyStore, str2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] j() {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auth0.android.authentication.storage.c.j():byte[]");
    }

    public final KeyStore.PrivateKeyEntry l() {
        KeyStore.PrivateKeyEntry privateKeyEntryK;
        String str = this.a;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                boolean zContainsAlias = keyStore.containsAlias(str);
                String str2 = this.c;
                if (zContainsAlias) {
                    KeyStore.PrivateKeyEntry privateKeyEntryK2 = k(keyStore, str);
                    if (privateKeyEntryK2 != null) {
                        return privateKeyEntryK2;
                    }
                } else if (keyStore.containsAlias(str2) && (privateKeyEntryK = k(keyStore, str2)) != null) {
                    return privateKeyEntryK;
                }
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 25);
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str2, 3).setCertificateSubject(new X500Principal("CN=Auth0.Android,O=Auth0")).setCertificateSerialNumber(BigInteger.ONE).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).setKeySize(APSEvent.EXCEPTION_LOG_SIZE).setEncryptionPaddings("OAEPPadding").setDigests("SHA-1", "SHA-256").setBlockModes("ECB").build();
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(keyGenParameterSpecBuild);
                keyPairGenerator.generateKeyPair();
                return k(keyStore, str2);
            } catch (InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | ProviderException | CertificateException e) {
                Log.e(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "The device can't generate a new RSA Key pair.", e);
                throw new IncompatibleDeviceException(e);
            }
        } catch (IOException e2) {
            e = e2;
            this.g();
            this.f();
            throw new CryptoException("The existing RSA key pair could not be recovered and has been deleted. This occasionally happens when the Lock Screen settings are changed. You can safely retry this operation.", e);
        } catch (UnrecoverableEntryException e3) {
            e = e3;
            this.g();
            this.f();
            throw new CryptoException("The existing RSA key pair could not be recovered and has been deleted. This occasionally happens when the Lock Screen settings are changed. You can safely retry this operation.", e);
        }
    }
}
