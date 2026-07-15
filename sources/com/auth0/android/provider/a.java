package com.auth0.android.provider;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final List a = Collections.singletonList("RS256");
    public final Signature b;

    public a(PublicKey publicKey) throws InvalidKeyException {
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            this.b = signature;
            signature.initVerify(publicKey);
        } catch (NoSuchAlgorithmException unused) {
        }
    }
}
