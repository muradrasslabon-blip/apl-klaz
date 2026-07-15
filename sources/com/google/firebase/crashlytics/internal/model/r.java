package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements com.google.firebase.encoders.c {
    public static final r a = new r();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("processName");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("pid");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("importance");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("defaultProcess");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        c2 c2Var = (c2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((z0) c2Var).a);
        z0 z0Var = (z0) c2Var;
        dVar.c(c, z0Var.b);
        dVar.c(d, z0Var.c);
        dVar.a(e, z0Var.d);
    }
}
