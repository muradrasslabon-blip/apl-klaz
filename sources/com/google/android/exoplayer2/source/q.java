package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends p {
    public q(Object obj) {
        super(obj, -1, -1, -1L, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.exoplayer2.source.p] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final q b(Object obj) {
        boolean zEquals = this.a.equals(obj);
        ?? pVar = this;
        if (!zEquals) {
            pVar = new p(obj, this.b, this.c, this.d, this.e);
        }
        return new q((p) pVar);
    }

    public q(Object obj, long j, int i) {
        super(obj, -1, -1, j, i);
    }
}
