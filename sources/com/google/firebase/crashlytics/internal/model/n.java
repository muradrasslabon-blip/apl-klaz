package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.firebase.encoders.c {
    public static final n a = new n();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("type");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("reason");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("frames");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("causedBy");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("overflowCount");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        x1 x1Var = (x1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((t0) x1Var).a);
        t0 t0Var = (t0) x1Var;
        dVar.f(c, t0Var.b);
        dVar.f(d, t0Var.c);
        dVar.f(e, t0Var.d);
        dVar.c(f, t0Var.e);
    }
}
