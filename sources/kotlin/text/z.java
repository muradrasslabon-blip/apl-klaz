package kotlin.text;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class z extends y {
    public static String r0(int i, String str) {
        str.getClass();
        if (i < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String s0(int i, String str) {
        str.getClass();
        if (i < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return w0(length, str);
    }

    public static Character t0(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    public static char u0(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        com.google.gson.internal.b.t("Char sequence is empty.");
        return (char) 0;
    }

    public static char v0(String str) {
        kotlin.random.c cVar = kotlin.random.d.a;
        if (str.length() != 0) {
            return str.charAt(kotlin.random.d.b.c(str.length()));
        }
        com.google.gson.internal.b.t("Char sequence is empty.");
        return (char) 0;
    }

    public static String w0(int i, String str) {
        str.getClass();
        if (i < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static String x0(int i, String str) {
        str.getClass();
        if (i < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }
}
