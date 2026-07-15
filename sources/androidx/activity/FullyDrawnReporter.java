package androidx.activity;

import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class FullyDrawnReporter {
    public final Executor a;
    public final Object b;
    public boolean c;
    public final ArrayList d;

    public FullyDrawnReporter(Executor executor, e eVar) {
        executor.getClass();
        this.a = executor;
        this.b = new Object();
        this.d = new ArrayList();
    }
}
