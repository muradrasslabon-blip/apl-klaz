package com.google.firebase.crashlytics.internal.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.firebase.encoders.c {
    public static final p a = new p();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a(AppMeasurementSdk.ConditionalUserProperty.NAME);
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("importance");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("frames");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        a2 a2Var = (a2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((v0) a2Var).a);
        v0 v0Var = (v0) a2Var;
        dVar.c(c, v0Var.b);
        dVar.f(d, v0Var.c);
    }
}
