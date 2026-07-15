package androidx.core.util;

import com.adyen.checkout.components.core.Address;
import com.braze.l1;
import com.braze.models.r;
import java.io.PrintWriter;
import java.util.Locale;
import okhttp3.internal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final Object a = new Object();
    public static char[] b = new char[24];

    public static void a(Object obj, StringBuilder sb) {
        int iLastIndexOf;
        if (obj == null) {
            sb.append(Address.ADDRESS_NULL_PLACEHOLDER);
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(iLastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static void b(String str, boolean z) {
        if (z) {
            return;
        }
        com.google.gson.internal.b.n(str);
    }

    public static void c(boolean z) {
        if (z) {
            return;
        }
        f.m();
    }

    public static void d(int i, int i2, int i3, String str) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    public static void e(int i) {
        if (i >= 0) {
            return;
        }
        f.m();
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        r.c(str);
    }

    public static void g(String str, boolean z) {
        if (z) {
            return;
        }
        l1.a(str);
    }

    public static void h(long j, PrintWriter printWriter) {
        synchronized (a) {
            printWriter.print(new String(b, 0, i(j)));
        }
    }

    public static int i(long j) {
        char c;
        int i;
        int i2;
        int i3;
        if (b.length < 0) {
            b = new char[0];
        }
        char[] cArr = b;
        if (j == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j > 0) {
            c = '+';
        } else {
            j = -j;
            c = '-';
        }
        int i4 = (int) (j % 1000);
        int iFloor = (int) Math.floor(j / 1000);
        if (iFloor > 86400) {
            i = iFloor / 86400;
            iFloor -= 86400 * i;
        } else {
            i = 0;
        }
        if (iFloor > 3600) {
            i2 = iFloor / 3600;
            iFloor -= i2 * 3600;
        } else {
            i2 = 0;
        }
        if (iFloor > 60) {
            int i5 = iFloor / 60;
            iFloor -= i5 * 60;
            i3 = i5;
        } else {
            i3 = 0;
        }
        cArr[0] = c;
        int iJ = j(cArr, i, 'd', 1, false, 0);
        int iJ2 = j(cArr, i2, 'h', iJ, iJ != 1, 0);
        int iJ3 = j(cArr, i3, 'm', iJ2, iJ2 != 1, 0);
        int iJ4 = j(cArr, i4, 'm', j(cArr, iFloor, 's', iJ3, iJ3 != 1, 0), true, 0);
        cArr[iJ4] = 's';
        return iJ4 + 1;
    }

    public static int j(char[] cArr, int i, char c, int i2, boolean z, int i3) {
        int i4;
        if (!z && i <= 0) {
            return i2;
        }
        if ((!z || i3 < 3) && i <= 99) {
            i4 = i2;
        } else {
            int i5 = i / 100;
            cArr[i2] = (char) (i5 + 48);
            i4 = i2 + 1;
            i -= i5 * 100;
        }
        if ((z && i3 >= 2) || i > 9 || i2 != i4) {
            int i6 = i / 10;
            cArr[i4] = (char) (i6 + 48);
            i4++;
            i -= i6 * 10;
        }
        cArr[i4] = (char) (i + 48);
        cArr[i4 + 1] = c;
        return i4 + 2;
    }
}
