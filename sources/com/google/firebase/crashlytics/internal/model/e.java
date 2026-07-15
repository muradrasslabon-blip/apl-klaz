package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.firebase.encoders.c {
    public static final e a = new e();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("files");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("orgId");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        s1 s1Var = (s1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((g0) s1Var).a);
        dVar.f(c, ((g0) s1Var).b);
    }
}
