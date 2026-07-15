package com.google.firebase.sessions;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.firebase.encoders.c {
    public static final c a = new c();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("packageName");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("versionName");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("appBuildVersion");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("deviceManufacturer");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("currentProcessDetails");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("appProcessDetails");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        a aVar = (a) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, aVar.a);
        dVar.f(c, aVar.b);
        dVar.f(d, aVar.c);
        dVar.f(e, Build.MANUFACTURER);
        dVar.f(f, aVar.d);
        dVar.f(g, aVar.e);
    }
}
