package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements androidx.camera.camera2.pipe.u0, androidx.camera.camera2.pipe.r1 {
    public final CaptureResult a;
    public final String b;

    public p(CaptureResult captureResult, String str) {
        captureResult.getClass();
        str.getClass();
        this.a = captureResult;
        this.b = str;
    }

    @Override // androidx.camera.camera2.pipe.r1
    public final Object H(kotlin.jvm.internal.f fVar) {
        boolean zEquals = fVar.equals(kotlin.jvm.internal.k0.a(CaptureResult.class));
        CaptureResult captureResult = this.a;
        if (zEquals) {
            captureResult.getClass();
            return captureResult;
        }
        if (!fVar.equals(kotlin.jvm.internal.k0.a(TotalCaptureResult.class)) || captureResult == null) {
            return null;
        }
        return captureResult;
    }

    public final String toString() {
        return "FrameMetadata(camera: " + ((Object) androidx.camera.camera2.pipe.r.b(this.b)) + ", frameNumber: " + this.a.getFrameNumber() + ')';
    }
}
