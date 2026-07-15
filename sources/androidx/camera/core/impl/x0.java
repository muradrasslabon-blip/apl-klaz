package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface x0 {
    static void t(s1 s1Var, x0 x0Var, x0 x0Var2, g gVar) {
        if (!Objects.equals(gVar, k1.o0)) {
            s1Var.s(gVar, x0Var2.g(gVar), x0Var2.e(gVar));
            return;
        }
        androidx.camera.core.resolutionselector.b bVar = (androidx.camera.core.resolutionselector.b) x0Var2.h(gVar, null);
        androidx.camera.core.resolutionselector.b bVar2 = (androidx.camera.core.resolutionselector.b) x0Var.h(gVar, null);
        w0 w0VarG = x0Var2.g(gVar);
        if (bVar == null) {
            bVar = bVar2;
        } else if (bVar2 != null) {
            androidx.camera.core.resolutionselector.a aVar = bVar2.a;
            androidx.camera.core.resolutionselector.c cVar = bVar2.b;
            androidx.camera.core.resolutionselector.a aVar2 = bVar.a;
            if (aVar2 != null) {
                aVar = aVar2;
            }
            androidx.camera.core.resolutionselector.c cVar2 = bVar.b;
            if (cVar2 != null) {
                cVar = cVar2;
            }
            bVar = new androidx.camera.core.resolutionselector.b(aVar, cVar);
        }
        s1Var.s(gVar, w0VarG, bVar);
    }

    static w1 x(x0 x0Var, x0 x0Var2) {
        if (x0Var == null && x0Var2 == null) {
            return w1.c;
        }
        s1 s1VarP = x0Var2 != null ? s1.p(x0Var2) : s1.k();
        if (x0Var != null) {
            Iterator it = x0Var.a().iterator();
            while (it.hasNext()) {
                t(s1VarP, x0Var2, x0Var, (g) it.next());
            }
        }
        return w1.i(s1VarP);
    }

    Set a();

    void b(androidx.camera.camera2.interop.e eVar);

    boolean c(g gVar);

    Object d(g gVar, w0 w0Var);

    Object e(g gVar);

    Set f(g gVar);

    w0 g(g gVar);

    Object h(g gVar, Object obj);
}
