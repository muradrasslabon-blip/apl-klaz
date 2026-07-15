package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class w1 implements x0 {
    public static final androidx.browser.trusted.c b;
    public static final w1 c;
    public final TreeMap a;

    static {
        androidx.browser.trusted.c cVar = new androidx.browser.trusted.c(1);
        b = cVar;
        c = new w1(new TreeMap(cVar));
    }

    public w1(TreeMap treeMap) {
        this.a = treeMap;
    }

    public static w1 i(x0 x0Var) {
        if (w1.class.equals(x0Var.getClass())) {
            return (w1) x0Var;
        }
        TreeMap treeMap = new TreeMap(b);
        for (g gVar : x0Var.a()) {
            Set<w0> setF = x0Var.f(gVar);
            ArrayMap arrayMap = new ArrayMap();
            for (w0 w0Var : setF) {
                arrayMap.put(w0Var, x0Var.d(gVar, w0Var));
            }
            treeMap.put(gVar, arrayMap);
        }
        return new w1(treeMap);
    }

    @Override // androidx.camera.core.impl.x0
    public final Set a() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // androidx.camera.core.impl.x0
    public final void b(androidx.camera.camera2.interop.e eVar) {
        for (Map.Entry entry : this.a.tailMap(new g("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((g) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            g gVar = (g) entry.getKey();
            androidx.camera.camera2.interop.f fVar = (androidx.camera.camera2.interop.f) eVar.b;
            x0 x0Var = (x0) eVar.c;
            gVar.getClass();
            fVar.b.s(gVar, x0Var.g(gVar), x0Var.e(gVar));
        }
    }

    @Override // androidx.camera.core.impl.x0
    public final boolean c(g gVar) {
        return this.a.containsKey(gVar);
    }

    @Override // androidx.camera.core.impl.x0
    public final Object d(g gVar, w0 w0Var) {
        Map map = (Map) this.a.get(gVar);
        if (map == null) {
            com.google.firebase.datatransport.c.a(gVar, "Option does not exist: ");
            return null;
        }
        if (map.containsKey(w0Var)) {
            return map.get(w0Var);
        }
        retrofit2.q0.d("Option does not exist: ", gVar, " with priority=", w0Var);
        return null;
    }

    @Override // androidx.camera.core.impl.x0
    public final Object e(g gVar) {
        Map map = (Map) this.a.get(gVar);
        if (map != null) {
            return map.get((w0) Collections.min(map.keySet()));
        }
        com.google.firebase.datatransport.c.a(gVar, "Option does not exist: ");
        return null;
    }

    @Override // androidx.camera.core.impl.x0
    public final Set f(g gVar) {
        Map map = (Map) this.a.get(gVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.x0
    public final w0 g(g gVar) {
        Map map = (Map) this.a.get(gVar);
        if (map != null) {
            return (w0) Collections.min(map.keySet());
        }
        com.google.firebase.datatransport.c.a(gVar, "Option does not exist: ");
        return null;
    }

    @Override // androidx.camera.core.impl.x0
    public final Object h(g gVar, Object obj) {
        Map map = (Map) this.a.get(gVar);
        return map == null ? obj : map.get((w0) Collections.min(map.keySet()));
    }
}
