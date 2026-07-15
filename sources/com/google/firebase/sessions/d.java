package com.google.firebase.sessions;

import android.os.Build;
import com.amazon.device.ads.DtbDeviceData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.firebase.encoders.c {
    public static final d a = new d();
    public static final com.google.firebase.encoders.b b = com.google.firebase.encoders.b.a("appId");
    public static final com.google.firebase.encoders.b c = com.google.firebase.encoders.b.a("deviceModel");
    public static final com.google.firebase.encoders.b d = com.google.firebase.encoders.b.a("sessionSdkVersion");
    public static final com.google.firebase.encoders.b e = com.google.firebase.encoders.b.a(DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY);
    public static final com.google.firebase.encoders.b f = com.google.firebase.encoders.b.a("logEnvironment");
    public static final com.google.firebase.encoders.b g = com.google.firebase.encoders.b.a("androidAppInfo");

    @Override // com.google.firebase.encoders.a
    public final void a(Object obj, Object obj2) {
        b bVar = (b) obj;
        com.google.firebase.encoders.d dVar = (com.google.firebase.encoders.d) obj2;
        dVar.f(b, bVar.a);
        dVar.f(c, Build.MODEL);
        dVar.f(d, "3.0.5");
        dVar.f(e, Build.VERSION.RELEASE);
        dVar.f(f, bVar.b);
        dVar.f(g, bVar.c);
    }
}
