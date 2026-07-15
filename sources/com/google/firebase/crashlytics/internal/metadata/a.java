package com.google.firebase.crashlytics.internal.metadata;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.firebase.encoders.c {
    public static final a a = new a();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("rolloutId");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("parameterKey");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("parameterValue");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("variantId");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("templateVersion");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        n nVar = (n) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((b) nVar).b);
        b bVar = (b) nVar;
        dVar.f(c, bVar.c);
        dVar.f(d, bVar.d);
        dVar.f(e, bVar.e);
        dVar.b(f, bVar.f);
    }
}
