package androidx.recyclerview.widget;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends a1 {
    public final g a;

    public r0(c cVar) {
        q0 q0Var = new q0(this);
        b bVar = new b(this);
        synchronized (c.a) {
            try {
                if (c.b == null) {
                    c.b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g gVar = new g(bVar, new androidx.compose.foundation.text.input.internal.e0(22, c.b, cVar));
        this.a = gVar;
        gVar.d.add(q0Var);
    }

    public final Object a(int i) {
        return this.a.f.get(i);
    }

    public void b(List list) {
        g gVar = this.a;
        b bVar = gVar.a;
        int i = gVar.g + 1;
        gVar.g = i;
        List list2 = gVar.e;
        if (list == list2) {
            return;
        }
        if (list == null) {
            int size = list2.size();
            gVar.e = null;
            gVar.f = Collections.EMPTY_LIST;
            bVar.b(0, size);
            gVar.a();
            return;
        }
        if (list2 != null) {
            ((Executor) gVar.b.b).execute(new e(gVar, list2, list, i));
            return;
        }
        gVar.e = list;
        gVar.f = Collections.unmodifiableList(list);
        bVar.a(0, list.size());
        gVar.a();
    }

    @Override // androidx.recyclerview.widget.a1
    public final int getItemCount() {
        return this.a.f.size();
    }
}
