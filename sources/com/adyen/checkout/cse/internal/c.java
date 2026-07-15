package com.adyen.checkout.cse.internal;

import com.adyen.checkout.cse.EncryptionException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final JSONObject b;
    public final KeyFactory a;

    static {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", "RSA-OAEP-256");
        jSONObject.put("enc", "A256GCM");
        jSONObject.put("version", "1");
        b = jSONObject;
    }

    public c() {
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            keyFactory.getClass();
            this.a = keyFactory;
        } catch (NoSuchAlgorithmException e) {
            throw new EncryptionException("RSA KeyFactory not found", e);
        }
    }
}
