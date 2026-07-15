package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Trace;
import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements androidx.camera.camera2.pipe.j0 {
    public final TotalCaptureResult a;
    public final p b;

    public o(TotalCaptureResult totalCaptureResult, String str, androidx.camera.camera2.pipe.k1 k1Var) {
        Map mapF;
        str.getClass();
        k1Var.getClass();
        this.a = totalCaptureResult;
        this.b = new p(totalCaptureResult, str);
        try {
            Trace.beginSection("physicalCaptureResults");
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                mapF = b0.a(totalCaptureResult);
                mapF.getClass();
            } else {
                mapF = i >= 28 ? x.f(totalCaptureResult) : kotlin.collections.h0.a;
            }
            if (mapF != null && !mapF.isEmpty()) {
                ArrayMap arrayMap = new ArrayMap(mapF.size());
                for (Map.Entry entry : mapF.entrySet()) {
                    String str2 = (String) entry.getKey();
                    androidx.camera.camera2.pipe.r.a(str2);
                    arrayMap.put(new androidx.camera.camera2.pipe.r(str2), new p((CaptureResult) entry.getValue(), str2));
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.camera.camera2.pipe.r1
    public final Object H(kotlin.jvm.internal.f fVar) {
        if (fVar.equals(kotlin.jvm.internal.k0.a(CaptureResult.class)) || fVar.equals(kotlin.jvm.internal.k0.a(TotalCaptureResult.class))) {
            return this.a;
        }
        return null;
    }

    @Override // androidx.camera.camera2.pipe.j0
    public final p getMetadata() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameInfo(camera: ");
        p pVar = this.b;
        sb.append((Object) androidx.camera.camera2.pipe.r.b(pVar.b));
        sb.append(", frameNumber: ");
        sb.append(pVar.a.getFrameNumber());
        sb.append(')');
        return sb.toString();
    }
}
