package androidx.concurrent.futures;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final Throwable a;

    static {
        new c(new b("Failure occurred while trying to finish a future.", 0));
    }

    public c(Throwable th) {
        boolean z = h.d;
        th.getClass();
        this.a = th;
    }
}
