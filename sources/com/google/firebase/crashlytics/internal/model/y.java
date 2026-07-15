package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements com.google.firebase.encoders.c {
    public static final y a = new y();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("platform");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("version");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("buildVersion");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("jailbroken");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        k2 k2Var = (k2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.c(b, ((i1) k2Var).a);
        i1 i1Var = (i1) k2Var;
        dVar.f(c, i1Var.b);
        dVar.f(d, i1Var.c);
        dVar.a(e, i1Var.d);
    }
}
