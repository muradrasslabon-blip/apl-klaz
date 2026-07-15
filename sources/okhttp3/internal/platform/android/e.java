package okhttp3.internal.platform.android;

import io.ktor.util.p;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class e implements n {
    public static final ebk.util.sponsored_ads.liberty_config.c e = new ebk.util.sponsored_ads.liberty_config.c(3, 0);
    public final Class a;
    public final Method b;
    public final Method c;
    public final Method d;

    public e(Class cls) throws NoSuchMethodException {
        this.a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.b = declaredMethod;
        cls.getMethod("setHostname", String.class);
        this.c = cls.getMethod("getAlpnSelectedProtocol", null);
        this.d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // okhttp3.internal.platform.android.n
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.isInstance(sSLSocket);
    }

    @Override // okhttp3.internal.platform.android.n
    public final boolean b() {
        boolean z = okhttp3.internal.platform.c.e;
        return okhttp3.internal.platform.c.e;
    }

    @Override // okhttp3.internal.platform.android.n
    public final String c(SSLSocket sSLSocket) {
        if (this.a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.c.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, kotlin.text.a.a);
                }
            } catch (IllegalAccessException e2) {
                okhttp3.internal.f.f(e2);
                return null;
            } catch (InvocationTargetException e3) {
                Throwable cause = e3.getCause();
                if (!(cause instanceof NullPointerException) || !kotlin.jvm.internal.n.d(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    okhttp3.internal.f.f(e3);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // okhttp3.internal.platform.android.n
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (this.a.isInstance(sSLSocket)) {
            try {
                this.b.invoke(sSLSocket, Boolean.TRUE);
                Method method = this.d;
                okhttp3.internal.platform.e eVar = okhttp3.internal.platform.e.a;
                method.invoke(sSLSocket, p.d(list));
            } catch (IllegalAccessException e2) {
                okhttp3.internal.f.f(e2);
            } catch (InvocationTargetException e3) {
                okhttp3.internal.f.f(e3);
            }
        }
    }
}
