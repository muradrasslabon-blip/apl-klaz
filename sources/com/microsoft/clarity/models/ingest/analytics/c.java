package com.microsoft.clarity.models.ingest.analytics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends a {
    public final com.microsoft.clarity.models.ingest.d c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(long j, com.microsoft.clarity.models.observers.f fVar) {
        super(j, fVar);
        fVar.getClass();
        this.c = com.microsoft.clarity.models.ingest.d.BackGesture;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        return this.c;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        return "[" + (this.a - j) + ',' + this.c.a() + ']';
    }
}
