package atd.ae;

import atd.aj.getMessageVersion;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResult extends getMessageVersion {
    public ChallengeResult(String str) {
        super(str, atd.am.getSDKEphemeralPublicKey.JWE_INITIALIZATION_VECTOR_NOT_BASE64URL_ENCODED);
    }

    public ChallengeResult(byte[] bArr) {
        super(bArr);
    }
}
