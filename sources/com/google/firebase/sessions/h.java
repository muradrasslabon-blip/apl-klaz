package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.firebase.encoders.c {
    public static final h a = new h();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("sessionId");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("firstSessionId");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("sessionIndex");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("eventTimestampUs");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("dataCollectionStatus");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("firebaseInstallationId");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("firebaseAuthenticationToken");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        q0 q0Var = (q0) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, q0Var.a);
        dVar.f(c, q0Var.b);
        dVar.c(d, q0Var.c);
        dVar.b(e, q0Var.d);
        dVar.f(f, q0Var.e);
        dVar.f(g, q0Var.f);
        dVar.f(h, q0Var.g);
    }
}
