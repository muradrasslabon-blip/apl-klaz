package androidx.compose.ui.platform;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface z2 {
    long a();

    long b();

    default float c() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    default float d() {
        return 2.0f;
    }

    default long e() {
        return androidx.camera.camera2.impl.z.c(48.0f, 48.0f);
    }

    default float f() {
        return Float.MAX_VALUE;
    }

    float g();

    default float h() {
        return 16.0f;
    }
}
