package timber.log;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public final ThreadLocal a = new ThreadLocal();

    public void a(String str, Object... objArr) {
        j(3, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void b(Throwable th, Object... objArr) {
        j(3, th, "Failed to fetch ad bundle", Arrays.copyOf(objArr, objArr.length));
    }

    public void c(String str, Object... objArr) {
        j(6, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void d(Throwable th) {
        j(6, th, null, new Object[0]);
    }

    public void e(Throwable th, String str, Object... objArr) {
        j(6, th, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void f(Exception exc, String str, Object... objArr) {
        j(4, exc, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void g(String str, Object... objArr) {
        j(4, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public boolean h(int i) {
        return true;
    }

    public abstract void i(int i, String str, String str2, Throwable th);

    public final void j(int i, Throwable th, String str, Object... objArr) {
        ThreadLocal threadLocal = this.a;
        String str2 = (String) threadLocal.get();
        if (str2 != null) {
            threadLocal.remove();
        }
        if (h(i)) {
            if (str != null && str.length() != 0) {
                if (objArr.length != 0) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                }
                if (th != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((Object) str);
                    sb.append('\n');
                    StringWriter stringWriter = new StringWriter(UserVerificationMethods.USER_VERIFY_HANDPRINT);
                    PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    String string = stringWriter.toString();
                    string.getClass();
                    sb.append(string);
                    str = sb.toString();
                }
            } else {
                if (th == null) {
                    return;
                }
                StringWriter stringWriter2 = new StringWriter(UserVerificationMethods.USER_VERIFY_HANDPRINT);
                PrintWriter printWriter2 = new PrintWriter((Writer) stringWriter2, false);
                th.printStackTrace(printWriter2);
                printWriter2.flush();
                str = stringWriter2.toString();
                str.getClass();
            }
            i(i, str2, str, th);
        }
    }

    public void k(String str, Object... objArr) {
        j(2, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void l(String str, Object... objArr) {
        j(5, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void m(Throwable th) {
        j(5, th, null, new Object[0]);
    }

    public void n(Throwable th, String str, Object... objArr) {
        j(5, th, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void o(String str, Object... objArr) {
        j(7, null, str, Arrays.copyOf(objArr, objArr.length));
    }

    public void p(Throwable th) {
        j(7, th, null, new Object[0]);
    }

    public void q(Throwable th, String str, Object... objArr) {
        j(7, th, str, Arrays.copyOf(objArr, objArr.length));
    }
}
