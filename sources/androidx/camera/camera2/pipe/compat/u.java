package androidx.camera.camera2.pipe.compat;

import android.app.NotificationChannel;
import android.hardware.camera2.params.OutputConfiguration;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u {
    public static /* synthetic */ NotificationChannel a(CharSequence charSequence, String str) {
        return new NotificationChannel(str, charSequence, 3);
    }

    public static /* synthetic */ OutputConfiguration b(Size size, Class cls) {
        return new OutputConfiguration(size, cls);
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void d() {
    }
}
