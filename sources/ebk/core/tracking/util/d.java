package ebk.core.tracking.util;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static String a(d dVar, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        dVar.getClass();
        str.getClass();
        Charset charset = kotlin.text.a.a;
        byte[] bytes = "FPMg8X2^P%YzBz".getBytes(charset);
        bytes.getClass();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "HmacSHA512");
        Mac mac = Mac.getInstance("HmacSHA512");
        mac.init(secretKeySpec);
        String lowerCase = str.toLowerCase(ebk.core.b.a);
        lowerCase.getClass();
        byte[] bytes2 = lowerCase.getBytes(charset);
        bytes2.getClass();
        String strEncodeToString = Base64.encodeToString(mac.doFinal(bytes2), 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }
}
