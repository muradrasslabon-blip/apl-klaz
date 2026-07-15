package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.firebase.encoders.c {
    public static final b a = new b();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("pid");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("processName");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("reasonCode");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("importance");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("pss");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("rss");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("timestamp");
    public static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.a("traceFile");
    public static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.a("buildIdMappingForArch");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        p1 p1Var = (p1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.c(b, ((d0) p1Var).a);
        d0 d0Var = (d0) p1Var;
        dVar.f(c, d0Var.b);
        dVar.c(d, d0Var.c);
        dVar.c(e, d0Var.d);
        dVar.b(f, d0Var.e);
        dVar.b(g, d0Var.f);
        dVar.b(h, d0Var.g);
        dVar.f(i, d0Var.h);
        dVar.f(j, d0Var.i);
    }
}
