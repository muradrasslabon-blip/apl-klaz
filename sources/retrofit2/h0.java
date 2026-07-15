package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends a {
    @Override // retrofit2.a
    public final String c(int i, Method method) {
        Parameter parameter = method.getParameters()[i];
        if (!parameter.isNamePresent()) {
            return super.c(i, method);
        }
        return "parameter '" + parameter.getName() + '\'';
    }

    @Override // retrofit2.a
    public final Object d(Method method, Class cls, Object obj, Object[] objArr) {
        return l.a(method, cls, obj, objArr);
    }

    @Override // retrofit2.a
    public final boolean e(Method method) {
        return method.isDefault();
    }
}
