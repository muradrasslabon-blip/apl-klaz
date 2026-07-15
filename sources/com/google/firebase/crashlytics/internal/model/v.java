package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements com.google.firebase.encoders.c {
    public static final v a = new v();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("rolloutVariant");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("parameterKey");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("parameterValue");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("templateVersion");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        h2 h2Var = (h2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((e1) h2Var).a);
        e1 e1Var = (e1) h2Var;
        dVar.f(c, e1Var.b);
        dVar.f(d, e1Var.c);
        dVar.b(e, e1Var.d);
    }
}
