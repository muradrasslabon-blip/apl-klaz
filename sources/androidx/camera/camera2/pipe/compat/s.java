package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements androidx.camera.camera2.pipe.r1 {
    public final OutputConfiguration a;
    public final Surface b;

    public s(OutputConfiguration outputConfiguration) {
        this.a = outputConfiguration;
        this.b = outputConfiguration.getSurface();
    }

    @Override // androidx.camera.camera2.pipe.r1
    public final Object H(kotlin.jvm.internal.f fVar) {
        if (fVar.equals(kotlin.jvm.internal.k0.a(OutputConfiguration.class))) {
            return this.a;
        }
        return null;
    }

    public final void a(Surface surface) {
        surface.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            com.google.gson.internal.b.j(androidx.appcompat.app.s.m(i, "addSurface is not supported on API ", " (requires API 26)"));
        } else if (i >= 26) {
            v.a(this.a, surface);
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
