package IeltIF;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final a a = new a();

    public static void a(int i, String str, String str2) {
        String str3;
        try {
            String strConcat = b.a("~pL\b").concat(str);
            if (str2.length() <= 4000) {
                Log.println(i, strConcat, str2);
                return;
            }
            int length = str2.length() / 4000;
            int i2 = 0;
            while (i2 <= length) {
                int i3 = i2 + 1;
                int i4 = i3 * 4000;
                if (i4 >= str2.length()) {
                    str3 = b.a("lPnF\u0000") + i2 + b.a("\u0006\u0011") + str2.substring(i2 * 4000);
                } else {
                    str3 = b.a("lPnF\u0000") + i2 + b.a("\u0006\u0011") + str2.substring(i2 * 4000, i4);
                }
                Log.println(i, strConcat, str3);
                i2 = i3;
            }
        } catch (Exception unused) {
        }
    }

    public static void c(String str, String str2, Throwable... thArr) {
        a.b(6, str, str2, thArr);
    }

    public static void d(String str, String str2, Throwable... thArr) {
        a.b(4, str, str2, thArr);
    }

    public static void e(String str, String str2, Throwable... thArr) {
        a.b(5, str, str2, thArr);
    }

    public final void b(int i, String str, String str2, Throwable... thArr) {
        if (str == null) {
            try {
                str = b.a("rdP~\u007fhoH");
            } catch (Exception unused) {
                return;
            }
        }
        if (str2 == null) {
            str2 = b.a("RDp^\u0000Q]h");
        }
        if (i < 3) {
            return;
        }
        if (thArr.length <= 0) {
            a(i, str, str2);
            return;
        }
        a(i, str, str2 + '\n' + Log.getStackTraceString(thArr[0]));
    }
}
