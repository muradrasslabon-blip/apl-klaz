package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.firebase.encoders.c {
    public static final g a = new g();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("identifier");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("version");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("displayVersion");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("organization");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("installationUuid");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("developmentPlatform");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("developmentPlatformVersion");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        u1 u1Var = (u1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((k0) u1Var).a);
        k0 k0Var = (k0) u1Var;
        dVar.f(c, k0Var.b);
        dVar.f(d, k0Var.c);
        dVar.f(e, null);
        dVar.f(f, k0Var.d);
        dVar.f(g, k0Var.e);
        dVar.f(h, k0Var.f);
    }
}
