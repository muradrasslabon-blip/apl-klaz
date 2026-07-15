package okhttp3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends h0 {
    public final /* synthetic */ v b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte[] d;

    public g0(int i, v vVar, byte[] bArr) {
        this.b = vVar;
        this.c = i;
        this.d = bArr;
    }

    @Override // okhttp3.h0
    public final long a() {
        return this.c;
    }

    @Override // okhttp3.h0
    public final v b() {
        return this.b;
    }

    @Override // okhttp3.h0
    public final void e(okio.f fVar) {
        fVar.k0(this.c, this.d);
    }
}
