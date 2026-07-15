package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public c(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            t tVar = (t) entry.getValue();
            List arrayList = (List) this.a.get(tVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(tVar, arrayList);
            }
            arrayList.add((d) entry.getKey());
        }
    }

    public static void a(List list, LifecycleOwner lifecycleOwner, t tVar, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                d dVar = (d) list.get(size);
                Method method = dVar.b;
                try {
                    int i = dVar.a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, lifecycleOwner);
                    } else if (i == 2) {
                        method.invoke(obj, lifecycleOwner, tVar);
                    }
                } catch (IllegalAccessException e) {
                    retrofit2.q0.f(e);
                    return;
                } catch (InvocationTargetException e2) {
                    androidx.transition.l0.n("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
