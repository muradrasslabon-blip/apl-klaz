package ebk.util;

import android.content.Context;
import ebk.Main;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final Context a;

    public c(Context context) {
        this.a = context;
    }

    public static String a(String str) throws NoSuchAlgorithmException {
        str.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            byte[] bytes = str.getBytes(kotlin.text.a.a);
            bytes.getClass();
            messageDigest.update(bytes);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            string.getClass();
            return string;
        } catch (Exception e) {
            throw new NoSuchAlgorithmException(e);
        }
    }

    public static String b(String str) throws NoSuchAlgorithmException {
        str.getClass();
        try {
            com.kameleoon.network.j jVar = Main.e;
            Locale locale = ebk.core.b.a;
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = a(x.o0(lowerCase).toString()).toLowerCase(locale);
            lowerCase2.getClass();
            String string = x.o0(lowerCase2).toString();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = string.getBytes(charset);
            bytes.getClass();
            messageDigest.update(bytes, 0, bytes.length);
            String string2 = new BigInteger(1, messageDigest.digest()).toString(16);
            string2.getClass();
            return string2;
        } catch (Exception e) {
            throw new NoSuchAlgorithmException(e);
        }
    }

    public static String c(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            messageDigest.update(bytes, 0, bytes.length);
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            string.getClass();
            return string;
        } catch (Exception e) {
            throw new NoSuchAlgorithmException(e);
        }
    }
}
