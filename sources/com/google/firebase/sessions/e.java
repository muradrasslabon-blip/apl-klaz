package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.firebase.encoders.c {
    public static final e a = new e();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("performance");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("crashlytics");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("sessionSamplingRate");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        k kVar = (k) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, kVar.a);
        dVar.f(c, kVar.b);
        dVar.d(d, kVar.c);
    }
}
