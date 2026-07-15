package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface u1 extends androidx.camera.camera2.pipe.r1 {
    boolean D(InputConfiguration inputConfiguration, ArrayList arrayList, s1 s1Var);

    String F();

    CaptureRequest.Builder G(TotalCaptureResult totalCaptureResult);

    void J(int i);

    boolean P(List list, s1 s1Var);

    boolean Q(ArrayList arrayList, s1 s1Var);

    boolean U(a3 a3Var, ArrayList arrayList, s1 s1Var);

    boolean X(y2 y2Var);

    void Y();

    void p();

    CaptureRequest.Builder r(int i);

    boolean v(a4 a4Var);

    boolean y(ArrayList arrayList, s1 s1Var);
}
