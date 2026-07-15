package io.ktor.http.content;

import io.ktor.http.z;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends d {
    public final byte[] a;
    public final io.ktor.http.e b;

    public a(byte[] bArr, io.ktor.http.e eVar) {
        this.a = bArr;
        this.b = eVar;
    }

    @Override // io.ktor.http.content.f
    public final Long a() {
        return Long.valueOf(this.a.length);
    }

    @Override // io.ktor.http.content.f
    public final io.ktor.http.e b() {
        return this.b;
    }

    @Override // io.ktor.http.content.f
    public final z d() {
        return null;
    }

    @Override // io.ktor.http.content.d
    public final byte[] e() {
        return this.a;
    }
}
