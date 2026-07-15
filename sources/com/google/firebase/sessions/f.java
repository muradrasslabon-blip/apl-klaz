package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.firebase.encoders.c {
    public static final f a = new f();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("processName");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("pid");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("importance");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("defaultProcess");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, c0Var.a);
        dVar.c(c, c0Var.b);
        dVar.c(d, c0Var.c);
        dVar.a(e, c0Var.d);
    }
}
