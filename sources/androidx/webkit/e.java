package androidx.webkit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public final String a;
    public final String b;
    public final d c;

    public e(String str, d dVar) {
        if (str.isEmpty() || str.charAt(0) != '/') {
            com.google.gson.internal.b.n("Path should start with a slash '/'.");
            throw null;
        }
        if (!str.endsWith("/")) {
            com.google.gson.internal.b.n("Path should end with a slash '/'");
            throw null;
        }
        this.a = "iamcache.braze";
        this.b = str;
        this.c = dVar;
    }
}
