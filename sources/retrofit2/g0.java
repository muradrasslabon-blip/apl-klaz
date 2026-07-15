package retrofit2;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends a {
    @Override // retrofit2.a
    public final Object d(Method method, Class cls, Object obj, Object[] objArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            return l.a(method, cls, obj, objArr);
        }
        UjDApXYJO.a.i("Calling default methods on API 24 and 25 is not supported");
        return null;
    }

    @Override // retrofit2.a
    public final boolean e(Method method) {
        return method.isDefault();
    }
}
