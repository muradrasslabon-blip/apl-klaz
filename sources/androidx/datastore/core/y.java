package androidx.datastore.core;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class y implements a {
    public final File a;
    public final u0 b;
    public final AtomicBoolean c;

    public y(File file, u0 u0Var) {
        u0Var.getClass();
        this.a = file;
        this.b = u0Var;
        this.c = new AtomicBoolean(false);
    }

    @Override // androidx.datastore.core.a
    public final void close() {
        this.c.set(true);
    }
}
