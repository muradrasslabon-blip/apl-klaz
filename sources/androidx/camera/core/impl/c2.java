package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface c2 extends x0 {
    @Override // androidx.camera.core.impl.x0
    default Set a() {
        return getConfig().a();
    }

    @Override // androidx.camera.core.impl.x0
    default void b(androidx.camera.camera2.interop.e eVar) {
        getConfig().b(eVar);
    }

    @Override // androidx.camera.core.impl.x0
    default boolean c(g gVar) {
        return getConfig().c(gVar);
    }

    @Override // androidx.camera.core.impl.x0
    default Object d(g gVar, w0 w0Var) {
        return getConfig().d(gVar, w0Var);
    }

    @Override // androidx.camera.core.impl.x0
    default Object e(g gVar) {
        return getConfig().e(gVar);
    }

    @Override // androidx.camera.core.impl.x0
    default Set f(g gVar) {
        return getConfig().f(gVar);
    }

    @Override // androidx.camera.core.impl.x0
    default w0 g(g gVar) {
        return getConfig().g(gVar);
    }

    x0 getConfig();

    @Override // androidx.camera.core.impl.x0
    default Object h(g gVar, Object obj) {
        return getConfig().h(gVar, obj);
    }
}
