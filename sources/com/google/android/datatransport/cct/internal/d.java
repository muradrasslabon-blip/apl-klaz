package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements com.google.firebase.encoders.c {
    public static final d a = new d();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("clientType");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("androidClientInfo");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        y yVar = (y) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((n) yVar).a);
        dVar.f(c, ((n) yVar).b);
    }
}
