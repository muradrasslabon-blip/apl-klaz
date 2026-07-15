package com.microsoft.clarity.models.ingest.analytics;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class p extends a {
    public final com.microsoft.clarity.models.ingest.d c;
    public final String d;

    public p(long j, com.microsoft.clarity.models.observers.f fVar, String str) {
        super(j, fVar);
        this.d = str;
        this.c = com.microsoft.clarity.models.ingest.d.Visibility;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public com.microsoft.clarity.models.ingest.d a() {
        return this.c;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public String b(long j) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a - j);
        sb.append(",");
        sb.append(a().a());
        sb.append(",\"");
        return b0.d(this.d, "\"]", sb);
    }
}
