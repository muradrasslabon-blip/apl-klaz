package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements com.google.firebase.encoders.c {
    public static final j a = new j();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("requestTimeMs");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("requestUptimeMs");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("clientInfo");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("logSource");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("logSourceName");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("logEvent");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("qosTier");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        f0 f0Var = (f0) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.b(b, ((t) f0Var).a);
        t tVar = (t) f0Var;
        dVar.b(c, tVar.b);
        dVar.f(d, tVar.c);
        dVar.f(e, tVar.d);
        dVar.f(f, tVar.e);
        dVar.f(g, tVar.f);
        dVar.f(h, tVar.g);
    }
}
