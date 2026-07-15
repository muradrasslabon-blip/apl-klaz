package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface t1 extends androidx.camera.camera2.pipe.r1, AutoCloseable {
    u1 A();

    boolean L(List list);

    Integer N(CaptureRequest captureRequest, a1 a1Var);

    Integer a0(CaptureRequest captureRequest, a1 a1Var);

    Surface getInputSurface();

    Integer o(ArrayList arrayList, a1 a1Var);

    Integer w0(ArrayList arrayList, a1 a1Var);

    boolean x();

    boolean y0();
}
