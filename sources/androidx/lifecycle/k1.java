package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {
    public final androidx.lifecycle.viewmodel.internal.d a = new androidx.lifecycle.viewmodel.internal.d();

    public final void d6(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        androidx.lifecycle.viewmodel.internal.d dVar = this.a;
        if (dVar != null) {
            if (dVar.a) {
                androidx.lifecycle.viewmodel.internal.d.b(autoCloseable);
                return;
            }
            synchronized (((androidx.lifecycle.viewmodel.internal.c) dVar.b)) {
                autoCloseable2 = (AutoCloseable) ((LinkedHashMap) dVar.c).put(str, autoCloseable);
            }
            androidx.lifecycle.viewmodel.internal.d.b(autoCloseable2);
        }
    }

    public final void e6() {
        androidx.lifecycle.viewmodel.internal.d dVar = this.a;
        if (dVar != null && !dVar.a) {
            dVar.a = true;
            synchronized (((androidx.lifecycle.viewmodel.internal.c) dVar.b)) {
                try {
                    Iterator it = ((LinkedHashMap) dVar.c).values().iterator();
                    while (it.hasNext()) {
                        androidx.lifecycle.viewmodel.internal.d.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = ((LinkedHashSet) dVar.d).iterator();
                    while (it2.hasNext()) {
                        androidx.lifecycle.viewmodel.internal.d.b((AutoCloseable) it2.next());
                    }
                    ((LinkedHashSet) dVar.d).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        g6();
    }

    public final AutoCloseable f6(String str) {
        AutoCloseable autoCloseable;
        androidx.lifecycle.viewmodel.internal.d dVar = this.a;
        if (dVar == null) {
            return null;
        }
        synchronized (((androidx.lifecycle.viewmodel.internal.c) dVar.b)) {
            autoCloseable = (AutoCloseable) ((LinkedHashMap) dVar.c).get(str);
        }
        return autoCloseable;
    }

    public void g6() {
    }
}
