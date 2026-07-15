package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.google.firebase.encoders.c {
    public static final i a = new i();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("eventTimeMs");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("eventCode");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("complianceData");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("eventUptimeMs");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("sourceExtension");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("sourceExtensionJsonProto3");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("timezoneOffsetSeconds");
    public static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.a("networkConnectionInfo");
    public static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.a("experimentIds");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        e0 e0Var = (e0) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.b(b, ((s) e0Var).a);
        s sVar = (s) e0Var;
        dVar.f(c, sVar.b);
        dVar.f(d, sVar.c);
        dVar.b(e, sVar.d);
        dVar.f(f, sVar.e);
        dVar.f(g, sVar.f);
        dVar.b(h, sVar.g);
        dVar.f(i, sVar.h);
        dVar.f(j, sVar.i);
    }
}
