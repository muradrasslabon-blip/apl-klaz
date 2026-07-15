package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends w1 {
    public static final w0 d = w0.OPTIONAL;

    public static s1 k() {
        return new s1(new TreeMap(w1.b));
    }

    public static s1 p(x0 x0Var) {
        TreeMap treeMap = new TreeMap(w1.b);
        for (g gVar : x0Var.a()) {
            Set<w0> setF = x0Var.f(gVar);
            ArrayMap arrayMap = new ArrayMap();
            for (w0 w0Var : setF) {
                arrayMap.put(w0Var, x0Var.d(gVar, w0Var));
            }
            treeMap.put(gVar, arrayMap);
        }
        return new s1(treeMap);
    }

    public final void s(g gVar, w0 w0Var, Object obj) {
        w0 w0Var2;
        TreeMap treeMap = this.a;
        Map map = (Map) treeMap.get(gVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(gVar, arrayMap);
            arrayMap.put(w0Var, obj);
            return;
        }
        w0 w0Var3 = (w0) Collections.min(map.keySet());
        if (Objects.equals(map.get(w0Var3), obj) || w0Var3 != (w0Var2 = w0.REQUIRED) || w0Var != w0Var2) {
            map.put(w0Var, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(gVar.a);
        sb.append(", existing value (");
        sb.append(w0Var3);
        Object obj2 = map.get(w0Var3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(w0Var);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void y(g gVar, Object obj) {
        s(gVar, d, obj);
    }

    public final void z(g gVar) {
        this.a.remove(gVar);
    }
}
