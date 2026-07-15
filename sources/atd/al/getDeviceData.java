package atd.al;

import atd.aj.getMessageVersion;
import atd.am.getSDKEphemeralPublicKey;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData extends getMessageVersion {
    public getDeviceData(String str) {
        super(str, getSDKEphemeralPublicKey.JWS_PAYLOAD_NOT_BASE64URL_ENCODED);
    }
}
