package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements s {
    public final c a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public a(c cVar, long j, long j2, long j3, long j4, long j5) {
        this.a = cVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        t tVar = new t(j, b.a(this.a.a(j), 0L, this.c, this.d, this.e, this.f));
        return new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.b;
    }
}
