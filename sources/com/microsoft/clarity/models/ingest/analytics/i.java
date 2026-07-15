package com.microsoft.clarity.models.ingest.analytics;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends a {
    public final com.microsoft.clarity.models.ingest.d c;
    public final int d;
    public final float e;
    public final float f;

    public i(long j, com.microsoft.clarity.models.observers.f fVar, int i, float f, float f2) {
        super(j, fVar);
        this.d = i;
        this.e = f;
        this.f = f2;
        this.c = com.microsoft.clarity.models.ingest.d.DoubleClick;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        return this.c;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        return "[" + (this.a - j) + "," + this.c.a() + "," + this.d + "," + StrictMath.round(this.e) + "," + StrictMath.round(this.f) + "]";
    }

    public final String toString() {
        return b(0L);
    }
}
