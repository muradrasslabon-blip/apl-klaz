package com.microsoft.clarity.models.ingest.analytics;

import java.util.HashMap;
import java.util.Map;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends a {
    public final /* synthetic */ int c;
    public final HashMap d;
    public final com.microsoft.clarity.models.ingest.d e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(long j, com.microsoft.clarity.models.observers.f fVar, HashMap map, int i) {
        super(j, fVar);
        this.c = i;
        fVar.getClass();
        switch (i) {
            case 1:
                super(j, fVar);
                this.d = map;
                this.e = com.microsoft.clarity.models.ingest.d.Metric;
                break;
            default:
                this.d = map;
                this.e = com.microsoft.clarity.models.ingest.d.Dimension;
                break;
        }
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        switch (this.c) {
        }
        return this.e;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        int i = this.c;
        HashMap map = this.d;
        com.microsoft.clarity.models.ingest.d dVar = this.e;
        long j2 = this.a;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append("[" + (j2 - j) + ',' + dVar.a());
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getValue();
                    str.getClass();
                    sb.append("," + ((g) entry.getKey()).a() + ",[\"" + w.v(w.v(w.v(w.v(str, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false) + "\"]");
                }
                sb.append("]");
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[" + (j2 - j) + ',' + dVar.a());
                for (Map.Entry entry2 : map.entrySet()) {
                    sb2.append("," + ((l) entry2.getKey()).ordinal() + ',' + ((Number) entry2.getValue()).longValue());
                }
                sb2.append("]");
                return sb2.toString();
        }
    }
}
