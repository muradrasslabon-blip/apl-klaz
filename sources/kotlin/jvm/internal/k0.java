package kotlin.jvm.internal;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class k0 {
    public static final l0 a;

    static {
        l0 l0Var = null;
        try {
            l0Var = (l0) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (l0Var == null) {
            l0Var = new l0();
        }
        a = l0Var;
    }

    public static f a(Class cls) {
        a.getClass();
        return new f(cls);
    }

    public static void b(p0 p0Var, r0 r0Var) {
        l0 l0Var = a;
        List listSingletonList = Collections.singletonList(r0Var);
        l0Var.getClass();
        listSingletonList.getClass();
        if (p0Var.d == null) {
            p0Var.d = listSingletonList;
        } else {
            com.google.gson.internal.b.m(p0Var, "Upper bounds of type parameter '", "' have already been initialized.");
        }
    }

    public static r0 c(Class cls) {
        f fVarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        list.getClass();
        return new r0(fVarA, list, 0);
    }

    public static r0 d(Class cls, kotlin.reflect.l lVar) {
        f fVarA = a(cls);
        List listSingletonList = Collections.singletonList(lVar);
        a.getClass();
        listSingletonList.getClass();
        return new r0(fVarA, listSingletonList, 0);
    }

    public static r0 e(Class cls, kotlin.reflect.l... lVarArr) {
        f fVarA = a(cls);
        List listL = kotlin.collections.t.L(lVarArr);
        a.getClass();
        return new r0(fVarA, listL, 0);
    }
}
