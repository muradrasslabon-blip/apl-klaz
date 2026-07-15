package tSRLqt;

import android.widget.EditText;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {
    public static String a = j1.a("Iil\u007fF8");
    public static String b = j1.a("Iil\u007fF8\u000e\f");
    public static String c = j1.a("rUY\"\u00077\u0017");
    public static String d = j1.a("\u001b27");
    public static String e = j1.a("tI^\"\r");
    public static String f = j1.a("Ti~7\u0018gO@EMM\nK_^");
    public static String g = j1.a("\u000e2");
    public static String h;

    static {
        j1.a("Xdav\u0018Ol\u000eNM\bof\u0017AF9C]&Sca");
        h = j1.a("bD^\\ApHMM|\\NB");
    }

    public static String a(String str) {
        try {
            byte[] bytes = str.getBytes(e);
            StringBuffer stringBuffer = new StringBuffer(bytes.length);
            for (byte b2 : bytes) {
                if (b2 < 33 || b2 > 126 || b2 == 34 || b2 == 37 || b2 == 39 || b2 == 44 || b2 == 92) {
                    stringBuffer.append('%');
                    char cForDigit = Character.forDigit((b2 >> 4) & 15, 16);
                    if (Character.isLetter(cForDigit)) {
                        cForDigit = (char) (cForDigit - ' ');
                    }
                    stringBuffer.append(cForDigit);
                    char cForDigit2 = Character.forDigit(b2 & 15, 16);
                    if (Character.isLetter(cForDigit2)) {
                        cForDigit2 = (char) (cForDigit2 - ' ');
                    }
                    stringBuffer.append(cForDigit2);
                } else {
                    stringBuffer.append((char) b2);
                }
            }
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException unused) {
            return f;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String b(EditText editText) {
        CharSequence contentDescription;
        try {
        } catch (Exception e2) {
            IeltIF.a.c(h, e2.getMessage(), new Throwable[0]);
        }
        if (editText.getHint() != null) {
            contentDescription = editText.getHint();
        } else {
            if (editText.getContentDescription() == null) {
                if (editText.getTag() != null) {
                    return editText.getTag().toString();
                }
                return String.valueOf(d(String.valueOf(editText.getId())));
            }
            contentDescription = editText.getContentDescription();
        }
        return contentDescription.toString();
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(c).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static int d(String str) {
        if (str == null || str.trim().equalsIgnoreCase("")) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            try {
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    i += cCharAt;
                }
            } catch (Exception unused) {
                return -2;
            }
        }
        return i;
    }
}
