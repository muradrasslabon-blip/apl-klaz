package com.google.firebase.crashlytics.internal.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.firebase.encoders.c {
    public static final j a = new j();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("generator");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("identifier");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("appQualitySessionId");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("startedAt");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("endedAt");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("crashed");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("app");
    public static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.a("user");
    public static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.a(ApsMetricsDataMap.APSMETRICS_FIELD_OS);
    public static final com.google.firebase.encoders.b k = com.google.firebase.encoders.b.a("device");
    public static final com.google.firebase.encoders.b l = com.google.firebase.encoders.b.a("events");
    public static final com.google.firebase.encoders.b m = com.google.firebase.encoders.b.a("generatorType");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        m2 m2Var = (m2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((j0) m2Var).a);
        j0 j0Var = (j0) m2Var;
        dVar.f(c, j0Var.b.getBytes(n2.a));
        dVar.f(d, j0Var.c);
        dVar.b(e, j0Var.d);
        dVar.f(f, j0Var.e);
        dVar.a(g, j0Var.f);
        dVar.f(h, j0Var.g);
        dVar.f(i, j0Var.h);
        dVar.f(j, j0Var.i);
        dVar.f(k, j0Var.j);
        dVar.f(l, j0Var.k);
        dVar.c(m, j0Var.l);
    }
}
