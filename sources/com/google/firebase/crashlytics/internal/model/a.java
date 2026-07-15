package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.firebase.encoders.c {
    public static final a a = new a();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("arch");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("libraryName");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("buildId");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        o1 o1Var = (o1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((e0) o1Var).a);
        e0 e0Var = (e0) o1Var;
        dVar.f(c, e0Var.b);
        dVar.f(d, e0Var.c);
    }
}
