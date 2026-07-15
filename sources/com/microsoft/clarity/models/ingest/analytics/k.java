package com.microsoft.clarity.models.ingest.analytics;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends a {
    public final int c;
    public final com.microsoft.clarity.models.ingest.d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(long j, com.microsoft.clarity.models.observers.f fVar, int i) {
        super(j, fVar);
        fVar.getClass();
        this.c = i;
        this.d = com.microsoft.clarity.models.ingest.d.Keystrokes;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        return this.d;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a - j);
        sb.append(',');
        sb.append(this.d.a());
        sb.append(',');
        return s.u(sb, this.c, ']');
    }
}
