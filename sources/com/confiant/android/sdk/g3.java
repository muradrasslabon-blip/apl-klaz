package com.confiant.android.sdk;

import com.amazon.device.ads.DtbDeviceDataRetriever;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g3 implements Function1 {
    public static final g3 a = new g3();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        i3 i3Var = (i3) obj;
        i3Var.getClass();
        String str = i3Var.a;
        String canonicalName = i3Var.b.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = DtbDeviceDataRetriever.ORIENTATION_UNKNOWN;
        }
        return androidx.camera.camera2.pipe.g1.r("[", str, "]::", canonicalName);
    }
}
