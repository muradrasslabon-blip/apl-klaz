package io.ktor.client.plugins;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends io.ktor.http.content.d {
    public final io.ktor.http.e a;
    public final long b;
    public final /* synthetic */ Object c;

    public g(io.ktor.http.e eVar, Object obj) {
        this.c = obj;
        if (eVar == null) {
            io.ktor.http.e eVar2 = io.ktor.http.b.a;
            eVar = io.ktor.http.b.b;
        }
        this.a = eVar;
        this.b = ((byte[]) obj).length;
    }

    @Override // io.ktor.http.content.f
    public final Long a() {
        return Long.valueOf(this.b);
    }

    @Override // io.ktor.http.content.f
    public final io.ktor.http.e b() {
        return this.a;
    }

    @Override // io.ktor.http.content.d
    public final byte[] e() {
        return (byte[]) this.c;
    }
}
