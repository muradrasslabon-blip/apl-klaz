package com.google.firebase.crashlytics.internal.model;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.google.firebase.encoders.c {
    public static final q a = new q();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a(ApsMetricsDataMap.APSMETRICS_FIELD_PLATFORMCATEGORY);
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("symbol");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("file");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("offset");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("importance");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        z1 z1Var = (z1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.b(b, ((x0) z1Var).a);
        x0 x0Var = (x0) z1Var;
        dVar.f(c, x0Var.b);
        dVar.f(d, x0Var.c);
        dVar.b(e, x0Var.d);
        dVar.c(f, x0Var.e);
    }
}
