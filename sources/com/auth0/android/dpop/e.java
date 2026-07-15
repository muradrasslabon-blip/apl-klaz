package com.auth0.android.dpop;

import android.util.Base64;
import android.util.Log;
import androidx.appcompat.view.menu.h;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import kotlin.collections.q;
import kotlin.m;
import kotlin.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final h a = new h(13);

    public static byte[] a(byte[] bArr) throws SignatureException {
        if (bArr[0] != 48) {
            throw new SignatureException("Invalid DER signature: Expected SEQUENCE");
        }
        m mVarC = c(1, bArr);
        int iIntValue = ((Number) mVarC.b).intValue();
        int i = 1 + iIntValue;
        if (((Number) mVarC.a).intValue() + i != bArr.length) {
            throw new SignatureException("Invalid DER signature: Length mismatch");
        }
        int i2 = iIntValue + 2;
        if (bArr[i] != 2) {
            throw new SignatureException("Invalid DER signature: Expected INTEGER for R");
        }
        m mVarC2 = c(i2, bArr);
        int iIntValue2 = ((Number) mVarC2.b).intValue() + i2;
        int iIntValue3 = ((Number) mVarC2.a).intValue() + iIntValue2;
        byte[] bArrL = q.l(iIntValue2, iIntValue3, bArr);
        int i3 = iIntValue3 + 1;
        if (bArr[iIntValue3] != 2) {
            throw new SignatureException("Invalid DER signature: Expected INTEGER for S");
        }
        m mVarC3 = c(i3, bArr);
        int iIntValue4 = ((Number) mVarC3.b).intValue() + i3;
        byte[] bArrL2 = q.l(iIntValue4, ((Number) mVarC3.a).intValue() + iIntValue4, bArr);
        if (bArrL.length > 1 && bArrL[0] == 0 && (bArrL[1] & 128) == 128) {
            bArrL = q.l(1, bArrL.length, bArrL);
        }
        if (bArrL2.length > 1 && bArrL2[0] == 0 && (bArrL2[1] & 128) == 128) {
            bArrL2 = q.l(1, bArrL2.length, bArrL2);
        }
        byte[] bArr2 = new byte[32];
        System.arraycopy(bArrL, 0, bArr2, 32 - bArrL.length, bArrL.length);
        byte[] bArr3 = new byte[32];
        System.arraycopy(bArrL2, 0, bArr3, 32 - bArrL2.length, bArrL2.length);
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, 64);
        System.arraycopy(bArr3, 0, bArrCopyOf, 32, 32);
        return bArrCopyOf;
    }

    public static JSONObject b(ECPublicKey eCPublicKey) throws JSONException {
        ECPoint w = eCPublicKey.getW();
        BigInteger affineX = w.getAffineX();
        BigInteger affineY = w.getAffineY();
        affineX.getClass();
        byte[] bArrH = h(affineX);
        affineY.getClass();
        byte[] bArrH2 = h(affineY);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("crv", "P-256");
        jSONObject.put("kty", "EC");
        jSONObject.put("x", d(bArrH));
        jSONObject.put("y", d(bArrH2));
        return jSONObject;
    }

    public static m c(int i, byte[] bArr) {
        byte b = bArr[i];
        int i2 = b & 255;
        int i3 = 1;
        if ((b & 128) != 0) {
            int i4 = b & 127;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                i5 = (i5 << 8) | (bArr[i + 1 + i6] & 255);
            }
            i3 = 1 + i4;
            i2 = i5;
        }
        return new m(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String d(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 11);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static final String e(String str, String str2, String str3, String str4) throws JSONException, NoSuchAlgorithmException {
        str2.getClass();
        if (!g()) {
            return null;
        }
        m mVarN = a.n();
        if (mVarN == null) {
            Log.e("DPoPUtil", "generateProof: Key pair is null");
            throw new DPoPException(b.KEY_PAIR_NOT_FOUND, null);
        }
        PrivateKey privateKey = (PrivateKey) mVarN.a;
        PublicKey publicKey = (PublicKey) mVarN.b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ClientData.KEY_TYPE, "dpop+jwt");
        jSONObject.put("alg", "ES256");
        publicKey.getClass();
        jSONObject.put("jwk", b((ECPublicKey) publicKey));
        String string = jSONObject.toString();
        string.getClass();
        Charset charset = kotlin.text.a.a;
        byte[] bytes = string.getBytes(charset);
        bytes.getClass();
        String strD = d(bytes);
        try {
            URI uri = new URI(str);
            String string2 = new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), uri.getPath(), null, null).toString();
            string2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("jti", UUID.randomUUID().toString());
            String upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            jSONObject2.put("htm", upperCase);
            jSONObject2.put("htu", string2);
            jSONObject2.put("iat", System.currentTimeMillis() / 1000);
            if (str3 != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes2 = str3.getBytes(charset);
                bytes2.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes2);
                bArrDigest.getClass();
                jSONObject2.put("ath", d(bArrDigest));
            }
            if (str4 != null) {
                jSONObject2.put("nonce", str4);
            }
            String string3 = jSONObject2.toString();
            string3.getClass();
            byte[] bytes3 = string3.getBytes(charset);
            bytes3.getClass();
            String strD2 = d(bytes3);
            byte[] bytes4 = (strD + "." + strD2).getBytes(charset);
            bytes4.getClass();
            try {
                Signature signature = Signature.getInstance("SHA256withECDSA");
                signature.initSign(privateKey);
                signature.update(bytes4);
                byte[] bArrSign = signature.sign();
                bArrSign.getClass();
                return i.d(strD, ".", strD2, ".", d(a(bArrSign)));
            } catch (Exception e) {
                Log.e("DPoPUtil", "Error signing data: ".concat(kotlin.d.e(e)));
                throw new DPoPException(b.SIGNING_ERROR, e);
            }
        } catch (URISyntaxException unused) {
            throw DPoPException.a;
        }
    }

    public static final String f() throws NoSuchAlgorithmException {
        if (!g()) {
            Log.e("DPoPUtil", "getPublicKeyJWK: Key pair is not present to generate JWK");
            return null;
        }
        m mVarN = a.n();
        PublicKey publicKey = mVarN != null ? (PublicKey) mVarN.b : null;
        if (publicKey == null) {
            return null;
        }
        if (!(publicKey instanceof ECPublicKey)) {
            Log.e("DPoPUtil", "Key is not a ECPublicKey: ".concat(publicKey.getClass().getName()));
            return null;
        }
        String string = b((ECPublicKey) publicKey).toString();
        string.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = string.getBytes(kotlin.text.a.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return d(bArrDigest);
    }

    public static final boolean g() {
        h hVar = a;
        hVar.getClass();
        try {
            Object value = ((r) hVar.a).getValue();
            value.getClass();
            return ((KeyStore) value).containsAlias("DPoPES256Alias");
        } catch (Exception e) {
            if (e instanceof KeyStoreException ? true : e instanceof NoSuchAlgorithmException ? true : e instanceof IOException ? true : e instanceof CertificateException) {
                throw new DPoPException(b.KEY_STORE_ERROR, e);
            }
            throw new DPoPException(b.UNKNOWN_ERROR, e);
        }
    }

    public static byte[] h(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length > 1 && byteArray[0] == 0) {
            byteArray = q.l(1, byteArray.length, byteArray);
        }
        if (byteArray.length >= 32) {
            return byteArray;
        }
        byte[] bArr = new byte[32];
        System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        return bArr;
    }
}
