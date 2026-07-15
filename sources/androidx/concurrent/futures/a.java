package androidx.concurrent.futures;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a c;
    public static final a d;
    public final boolean a;
    public final Throwable b;

    static {
        if (h.d) {
            d = null;
            c = null;
        } else {
            d = new a(false, null);
            c = new a(true, null);
        }
    }

    public a(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
