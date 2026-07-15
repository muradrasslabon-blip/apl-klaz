package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.firebase.encoders.c {
    public static final d a = new d();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("sdkVersion");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("gmpAppId");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("platform");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("installationUuid");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("firebaseInstallationId");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("firebaseAuthenticationToken");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("appQualitySessionId");
    public static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.a("buildVersion");
    public static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.a("displayVersion");
    public static final com.google.firebase.encoders.b k = com.google.firebase.encoders.b.a("session");
    public static final com.google.firebase.encoders.b l = com.google.firebase.encoders.b.a("ndkPayload");
    public static final com.google.firebase.encoders.b m = com.google.firebase.encoders.b.a("appExitInfo");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        n2 n2Var = (n2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((b0) n2Var).b);
        b0 b0Var = (b0) n2Var;
        dVar.f(c, b0Var.c);
        dVar.c(d, b0Var.d);
        dVar.f(e, b0Var.e);
        dVar.f(f, b0Var.f);
        dVar.f(g, b0Var.g);
        dVar.f(h, b0Var.h);
        dVar.f(i, b0Var.i);
        dVar.f(j, b0Var.j);
        dVar.f(k, b0Var.k);
        dVar.f(l, b0Var.l);
        dVar.f(m, b0Var.m);
    }
}
