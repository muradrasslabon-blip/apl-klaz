package com.microsoft.clarity.models.ingest;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j, String str, int i, com.microsoft.clarity.models.observers.f fVar, int i2) {
        super(j, str, i, fVar, i2);
        str.getClass();
        fVar.getClass();
    }

    @Override // com.microsoft.clarity.models.ingest.b
    public final b d(long j) {
        if (j == this.a) {
            return this;
        }
        return new k(j, c(j), this.c, this.d, this.e.a());
    }
}
