package com.microsoft.clarity.models.ingest.analytics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a {
    public final boolean c;
    public final com.microsoft.clarity.models.ingest.d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(long j, com.microsoft.clarity.models.observers.f fVar, boolean z) {
        super(j, fVar);
        fVar.getClass();
        this.c = z;
        this.d = com.microsoft.clarity.models.ingest.d.Baseline;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        return this.d;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        return "[" + (this.a - j) + ',' + this.d.a() + ',' + (this.c ? 1 : 0) + ",0,0,0,0,0,0,0,0,0]";
    }
}
