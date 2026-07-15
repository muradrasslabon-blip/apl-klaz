package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.firebase.encoders.c {
    public static final k a = new k();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("execution");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("customAttributes");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("internalKeys");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("background");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("currentProcessDetails");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("appProcessDetails");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("uiOrientation");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        d2 d2Var = (d2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((q0) d2Var).a);
        q0 q0Var = (q0) d2Var;
        dVar.f(c, q0Var.b);
        dVar.f(d, q0Var.c);
        dVar.f(e, q0Var.d);
        dVar.f(f, q0Var.e);
        dVar.f(g, q0Var.f);
        dVar.c(h, q0Var.g);
    }
}
