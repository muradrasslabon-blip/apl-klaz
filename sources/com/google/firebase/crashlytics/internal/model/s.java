package com.google.firebase.crashlytics.internal.model;

import com.amazon.device.ads.DtbDeviceData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.firebase.encoders.c {
    public static final s a = new s();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("batteryLevel");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("batteryVelocity");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("proximityOn");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a(DtbDeviceData.DEVICE_DATA_ORIENTATION_KEY);
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("ramUsed");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("diskUsed");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        e2 e2Var = (e2) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((b1) e2Var).a);
        b1 b1Var = (b1) e2Var;
        dVar.c(c, b1Var.b);
        dVar.a(d, b1Var.c);
        dVar.c(e, b1Var.d);
        dVar.b(f, b1Var.e);
        dVar.b(g, b1Var.f);
    }
}
