package com.microsoft.clarity.models.ingest;

import io.ktor.util.r;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends j {
    public final String b;
    public final int c;
    public final com.microsoft.clarity.models.observers.f d;
    public final d e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(long j, String str, int i, com.microsoft.clarity.models.observers.f fVar, int i2) {
        super(j);
        str.getClass();
        fVar.getClass();
        this.b = str;
        this.c = i;
        this.d = fVar;
        for (d dVar : d.values()) {
            if (dVar.a() == i2) {
                this.e = dVar;
                return;
            }
        }
        com.google.gson.internal.b.t("Array contains no element matching the predicate.");
        throw null;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        return c(this.a - j);
    }

    public final String c(long j) {
        String str = this.b;
        str.getClass();
        return x.X(str, r.r(x.G(str, '[', 0, 6) + 1, x.G(str, ',', 0, 6)), String.valueOf(j)).toString();
    }

    public abstract b d(long j);
}
