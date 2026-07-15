package atd.ae;

import atd.aj.getMessageVersion;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends getMessageVersion {
    public AuthenticationRequestParameters(String str) {
        super(str == null ? "" : str, atd.am.getSDKEphemeralPublicKey.JWE_KEY_NOT_BASE64URL_ENCODED);
    }

    public AuthenticationRequestParameters(byte[] bArr) {
        super(bArr == null ? new byte[0] : bArr);
    }
}
