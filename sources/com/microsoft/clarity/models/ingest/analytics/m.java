package com.microsoft.clarity.models.ingest.analytics;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends a {
    public final com.microsoft.clarity.models.ingest.d c;
    public final int d;
    public final int e;

    public m(long j, com.microsoft.clarity.models.observers.f fVar, int i, int i2) {
        super(j, fVar);
        this.d = i;
        this.e = i2;
        this.c = com.microsoft.clarity.models.ingest.d.Resize;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        return this.c;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a - j);
        sb.append(",");
        sb.append(this.c.a());
        sb.append(",");
        sb.append(this.d);
        sb.append(",");
        return s.n(this.e, "]", sb);
    }
}
