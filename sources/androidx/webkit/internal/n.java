package androidx.webkit.internal;

import androidx.appcompat.app.y0;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final o a;

    static {
        o dVar;
        try {
            dVar = new y0((WebViewProviderFactoryBoundaryInterface) org.chromium.support_lib_boundary.util.a.s(WebViewProviderFactoryBoundaryInterface.class, org.slf4j.helpers.l.H()), 11);
        } catch (ClassNotFoundException unused) {
            dVar = new d();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            q0.f(e);
            return;
        }
        a = dVar;
    }
}
