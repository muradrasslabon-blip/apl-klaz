package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import com.confiant.android.sdk.h5;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends CameraCaptureSession.StateCallback {
    public final e a;
    public final s1 b;
    public final m1 c;
    public final h5 d;
    public final Handler e;
    public final kotlinx.atomicfu.d f;
    public final kotlinx.atomicfu.d g;

    public k(e eVar, s1 s1Var, d4 d4Var, m1 m1Var, h5 h5Var, Handler handler) {
        s1Var.getClass();
        m1Var.getClass();
        handler.getClass();
        this.a = eVar;
        this.b = s1Var;
        this.c = m1Var;
        this.d = h5Var;
        this.e = handler;
        this.f = io.reactivex.rxjava3.plugins.a.e(d4Var);
        this.g = io.reactivex.rxjava3.plugins.a.e(null);
    }

    public final t1 a(CameraCaptureSession cameraCaptureSession, m1 m1Var) {
        t1 t1Var = (t1) this.g.a;
        if (t1Var != null) {
            return t1Var;
        }
        Handler handler = this.e;
        boolean z = cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession;
        e eVar = this.a;
        t1 dVar = z ? new d(eVar, (CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession, m1Var, handler) : new c(eVar, cameraCaptureSession, m1Var, handler);
        if (this.g.a(null, dVar)) {
            return dVar;
        }
        Object obj = this.g.a;
        obj.getClass();
        return (t1) obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onActive(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        this.b.f(a(cameraCaptureSession, this.c));
        h5 h5Var = this.d;
        if (h5Var != null) {
            this.a.c.getClass();
            Iterator it = ((List) ((kotlinx.atomicfu.d) h5Var.c).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onActive((androidx.camera.camera2.impl.d2) h5Var.b);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        m1 m1Var = this.c;
        a(cameraCaptureSession, m1Var);
        this.b.g(a(cameraCaptureSession, m1Var));
        h5 h5Var = this.d;
        if (h5Var != null) {
            this.a.c.getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                androidx.appcompat.app.c0.A((androidx.camera.camera2.impl.d2) h5Var.b, (kotlinx.atomicfu.d) h5Var.c);
            } else if (androidx.camera.core.c.H()) {
                Log.e("CXCP", "onCaptureQueueEmpty called for unsupported OS version.");
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        m1 m1Var = this.c;
        a(cameraCaptureSession, m1Var);
        t1 t1VarA = a(cameraCaptureSession, m1Var);
        s1 s1Var = this.b;
        s1Var.h(t1VarA);
        d4 d4Var = (d4) this.f.b(null);
        if (d4Var != null) {
            d4Var.a();
        }
        s1Var.a();
        h5 h5Var = this.d;
        if (h5Var != null) {
            h5Var.z(this.a.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        t1 t1VarA = a(cameraCaptureSession, this.c);
        s1 s1Var = this.b;
        s1Var.c(t1VarA);
        d4 d4Var = (d4) this.f.b(null);
        if (d4Var != null) {
            d4Var.a();
        }
        s1Var.a();
        h5 h5Var = this.d;
        if (h5Var != null) {
            h5Var.A(this.a.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        this.b.d(a(cameraCaptureSession, this.c));
        d4 d4Var = (d4) this.f.b(null);
        if (d4Var != null) {
            d4Var.a();
        }
        h5 h5Var = this.d;
        if (h5Var != null) {
            h5Var.B(this.a.c);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onReady(CameraCaptureSession cameraCaptureSession) {
        cameraCaptureSession.getClass();
        a(cameraCaptureSession, this.c);
        this.b.b(a(cameraCaptureSession, this.c));
        h5 h5Var = this.d;
        if (h5Var != null) {
            this.a.c.getClass();
            Iterator it = ((List) ((kotlinx.atomicfu.d) h5Var.c).a).iterator();
            while (it.hasNext()) {
                ((CameraCaptureSession.StateCallback) it.next()).onReady((androidx.camera.camera2.impl.d2) h5Var.b);
            }
        }
    }
}
