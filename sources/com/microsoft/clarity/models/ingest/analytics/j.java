package com.microsoft.clarity.models.ingest.analytics;

import androidx.camera.camera2.adapter.b0;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends p {
    public final String e;
    public final com.microsoft.clarity.models.ingest.d f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j, com.microsoft.clarity.models.observers.f fVar, String str, String str2) {
        super(j, fVar, str);
        fVar.getClass();
        str2.getClass();
        this.e = str2;
        this.f = com.microsoft.clarity.models.ingest.d.FragmentVisibility;
    }

    @Override // com.microsoft.clarity.models.ingest.analytics.p, com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        return this.f;
    }

    @Override // com.microsoft.clarity.models.ingest.analytics.p, com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        String str = this.e;
        str.getClass();
        String strV = w.v(w.v(w.v(w.v(str, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false);
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.a - j);
        sb.append(',');
        sb.append(this.f.a());
        sb.append(",\"");
        sb.append(strV);
        sb.append("\",\"");
        return b0.d(this.d, "\"]", sb);
    }
}
