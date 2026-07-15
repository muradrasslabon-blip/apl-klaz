package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.firebase.encoders.c {
    public static final m a = new m();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("threads");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("exception");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("appExitInfo");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("signal");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("binaries");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        b2 b2Var = (b2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((r0) b2Var).a);
        r0 r0Var = (r0) b2Var;
        dVar.f(c, r0Var.b);
        dVar.f(d, r0Var.c);
        dVar.f(e, r0Var.d);
        dVar.f(f, r0Var.e);
    }
}
