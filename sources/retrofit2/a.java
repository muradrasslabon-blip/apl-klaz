package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class a implements j {
    public static final a b = new a(0);
    public static final a c = new a(1);
    public static final a d = new a(2);
    public static final a e = new a(3);
    public static final a f = new a(4);
    public static final a g = new a(5);
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    public List a(Executor executor) {
        return Collections.singletonList(new k(executor));
    }

    public List b() {
        return Collections.EMPTY_LIST;
    }

    public String c(int i, Method method) {
        return "parameter #" + (i + 1);
    }

    public Object d(Method method, Class cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean e(Method method) {
        return false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // retrofit2.j
    public Object l(Object obj) {
        switch (this.a) {
            case 0:
                return obj.toString();
            case 1:
                okhttp3.m0 m0Var = (okhttp3.m0) obj;
                try {
                    okio.e eVar = new okio.e();
                    m0Var.N0().J0(eVar);
                    okhttp3.l0 l0Var = new okhttp3.l0(m0Var.e(), m0Var.d(), eVar);
                    m0Var.close();
                    return l0Var;
                } catch (Throwable th) {
                    m0Var.close();
                    throw th;
                }
            case 2:
                return (okhttp3.h0) obj;
            case 3:
                return (okhttp3.m0) obj;
            case 4:
                ((okhttp3.m0) obj).close();
                return kotlin.c0.a;
            default:
                ((okhttp3.m0) obj).close();
                return null;
        }
    }
}
