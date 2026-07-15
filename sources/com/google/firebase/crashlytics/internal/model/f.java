package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.firebase.encoders.c {
    public static final f a = new f();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("filename");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("contents");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        r1 r1Var = (r1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((h0) r1Var).a);
        dVar.f(c, ((h0) r1Var).b);
    }
}
