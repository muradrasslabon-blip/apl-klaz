package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.google.firebase.encoders.c {
    public static final w a = new w();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("rolloutId");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("variantId");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        g2 g2Var = (g2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((f1) g2Var).a);
        dVar.f(c, ((f1) g2Var).b);
    }
}
