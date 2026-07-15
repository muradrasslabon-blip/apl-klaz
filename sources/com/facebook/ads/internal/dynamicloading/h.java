package com.facebook.ads.internal.dynamicloading;

import androidx.transition.l0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements InvocationHandler {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                if (!"toString".equals(method.getName())) {
                    ((i) obj2).a = method;
                }
                return null;
            default:
                try {
                    return Class.forName(method.getDeclaringClass().getName(), true, androidx.webkit.internal.i.class.getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke((androidx.webkit.internal.i) obj2, objArr);
                } catch (InvocationTargetException e) {
                    throw e.getTargetException();
                } catch (ReflectiveOperationException e2) {
                    l0.m("Reflection failed for method ", method, e2);
                    return null;
                }
        }
    }
}
