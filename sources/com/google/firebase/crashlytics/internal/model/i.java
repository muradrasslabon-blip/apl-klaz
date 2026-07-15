package com.google.firebase.crashlytics.internal.model;

import com.amazon.device.ads.DtbDeviceData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.firebase.encoders.c {
    public static final i a = new i();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("arch");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a(DtbDeviceData.DEVICE_DATA_MODEL_KEY);
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("cores");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("ram");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("diskSpace");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("simulator");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("state");
    public static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.a("manufacturer");
    public static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.a("modelClass");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        v1 v1Var = (v1) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.c(b, ((n0) v1Var).a);
        n0 n0Var = (n0) v1Var;
        dVar.f(c, n0Var.b);
        dVar.c(d, n0Var.c);
        dVar.b(e, n0Var.d);
        dVar.b(f, n0Var.e);
        dVar.a(g, n0Var.f);
        dVar.c(h, n0Var.g);
        dVar.f(i, n0Var.h);
        dVar.f(j, n0Var.i);
    }
}
