package com.google.firebase.crashlytics.internal.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.firebase.encoders.c {
    public static final c a = new c();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("key");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a(AppMeasurementSdk.ConditionalUserProperty.VALUE);

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        q1 q1Var = (q1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((f0) q1Var).a);
        dVar.f(c, ((f0) q1Var).b);
    }
}
