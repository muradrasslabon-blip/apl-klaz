package com.microsoft.clarity.models.ingest.analytics;

import androidx.camera.camera2.adapter.b0;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends a {
    public final /* synthetic */ int c;
    public final String d;
    public final com.microsoft.clarity.models.ingest.d e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i, long j, com.microsoft.clarity.models.observers.f fVar, String str) {
        super(j, fVar);
        this.c = i;
        switch (i) {
            case 1:
                fVar.getClass();
                str.getClass();
                super(j, fVar);
                this.d = str;
                this.e = com.microsoft.clarity.models.ingest.d.GAID;
                break;
            case 2:
                fVar.getClass();
                super(j, fVar);
                this.d = str;
                this.e = com.microsoft.clarity.models.ingest.d.GAIDOptOut;
                break;
            default:
                fVar.getClass();
                str.getClass();
                this.d = str;
                this.e = com.microsoft.clarity.models.ingest.d.Custom;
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
        String str = this.d;
        com.microsoft.clarity.models.ingest.d dVar = this.e;
        long j2 = this.a;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                sb.append(j2 - j);
                sb.append(',');
                sb.append(dVar.a());
                sb.append(",\"");
                str.getClass();
                return b0.d(w.v(w.v(w.v(w.v(str, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false), "\"]", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(j2 - j);
                sb2.append(',');
                sb2.append(dVar.a());
                sb2.append(",\"");
                str.getClass();
                return b0.d(w.v(w.v(w.v(w.v(str, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false), "\"]", sb2);
            default:
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(j2 - j);
                sb3.append(',');
                sb3.append(dVar.a());
                sb3.append(",\"");
                str.getClass();
                return b0.d(w.v(w.v(w.v(w.v(str, "\\", "\\\\", false), "\"", "\\\"", false), "\r\n", " ", false), "\n", " ", false), "\"]", sb3);
        }
    }
}
