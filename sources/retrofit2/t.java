package retrofit2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends okhttp3.m0 {
    public final okhttp3.v c;
    public final long d;

    public t(okhttp3.v vVar, long j) {
        this.c = vVar;
        this.d = j;
    }

    @Override // okhttp3.m0
    public final okio.g N0() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }

    @Override // okhttp3.m0
    public final long d() {
        return this.d;
    }

    @Override // okhttp3.m0
    public final okhttp3.v e() {
        return this.c;
    }
}
