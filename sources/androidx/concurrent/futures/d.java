package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d d = new d(null, null);
    public final Runnable a;
    public final Executor b;
    public d c;

    public d(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
