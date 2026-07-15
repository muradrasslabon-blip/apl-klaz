package com.google.firebase.crashlytics.internal.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements com.google.firebase.encoders.c {
    public static final o a = new o();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a(AppMeasurementSdk.ConditionalUserProperty.NAME);
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("code");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("address");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        y1 y1Var = (y1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((u0) y1Var).a);
        u0 u0Var = (u0) y1Var;
        dVar.f(c, u0Var.b);
        dVar.b(d, u0Var.c);
    }
}
