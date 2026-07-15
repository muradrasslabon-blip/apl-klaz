package androidx.core.view;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public r(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(MenuProvider menuProvider) {
        this.b.remove(menuProvider);
        q qVar = (q) this.c.remove(menuProvider);
        if (qVar != null) {
            qVar.a.c(qVar.b);
            qVar.b = null;
        }
        this.a.run();
    }
}
