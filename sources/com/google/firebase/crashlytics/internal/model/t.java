package com.google.firebase.crashlytics.internal.model;

import com.zeotap.collect.consent.Consent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements com.google.firebase.encoders.c {
    public static final t a = new t();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("timestamp");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("type");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("app");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("device");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a(Consent.CONSENT_LOG);
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("rollouts");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        j2 j2Var = (j2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.b(b, ((p0) j2Var).a);
        p0 p0Var = (p0) j2Var;
        dVar.f(c, p0Var.b);
        dVar.f(d, p0Var.c);
        dVar.f(e, p0Var.d);
        dVar.f(f, p0Var.e);
        dVar.f(g, p0Var.f);
    }
}
