package com.google.android.datatransport.cct.internal;

import com.amazon.device.ads.DtbDeviceData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.firebase.encoders.c {
    public static final b a = new b();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("sdkVersion");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a(DtbDeviceData.DEVICE_DATA_MODEL_KEY);
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("hardware");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a("device");
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("product");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("osBuild");
    public static final com.google.firebase.encoders.b h = com.google.firebase.encoders.b.a("manufacturer");
    public static final com.google.firebase.encoders.b i = com.google.firebase.encoders.b.a("fingerprint");
    public static final com.google.firebase.encoders.b j = com.google.firebase.encoders.b.a("locale");
    public static final com.google.firebase.encoders.b k = com.google.firebase.encoders.b.a("country");
    public static final com.google.firebase.encoders.b l = com.google.firebase.encoders.b.a("mccMnc");
    public static final com.google.firebase.encoders.b m = com.google.firebase.encoders.b.a("applicationBuild");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        a aVar = (a) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, ((l) aVar).a);
        l lVar = (l) aVar;
        dVar.f(c, lVar.b);
        dVar.f(d, lVar.c);
        dVar.f(e, lVar.d);
        dVar.f(f, lVar.e);
        dVar.f(g, lVar.f);
        dVar.f(h, lVar.g);
        dVar.f(i, lVar.h);
        dVar.f(j, lVar.i);
        dVar.f(k, lVar.j);
        dVar.f(l, lVar.k);
        dVar.f(m, lVar.l);
    }
}
