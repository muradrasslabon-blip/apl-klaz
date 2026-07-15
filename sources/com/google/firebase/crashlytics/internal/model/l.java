package com.google.firebase.crashlytics.internal.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.firebase.encoders.c {
    public static final l a = new l();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("baseAddress");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("size");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a(AppMeasurementSdk.ConditionalUserProperty.NAME);
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("uuid");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        w1 w1Var = (w1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.b(b, ((s0) w1Var).a);
        s0 s0Var = (s0) w1Var;
        dVar.b(c, s0Var.b);
        dVar.f(d, s0Var.c);
        String str = s0Var.d;
        dVar.f(e, str != null ? str.getBytes(n2.a) : null);
    }
}
