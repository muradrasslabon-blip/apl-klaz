package androidx.camera.core.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.autofill.AutofillValue;
import android.view.textclassifier.TextClassifier;
import androidx.camera.core.d1;
import androidx.camera.core.s1;
import androidx.camera.core.t1;
import androidx.camera.view.b0;
import androidx.camera.view.r;
import androidx.compose.animation.core.v;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements d1, androidx.arch.core.util.a, s1, v, androidx.compose.runtime.h {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    public static /* bridge */ /* synthetic */ AutofillValue c(Object obj) {
        return (AutofillValue) obj;
    }

    public static /* bridge */ /* synthetic */ TextClassifier d(Object obj) {
        return (TextClassifier) obj;
    }

    public static /* synthetic */ void g() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new AssertionError(str + obj);
    }

    public static /* synthetic */ void i(Object obj, String str, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void j(Throwable th) {
        throw new IllegalStateException(th);
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // androidx.camera.core.d1
    public void a(t1 t1Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(t1Var.b.getWidth(), t1Var.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        t1Var.a(surface, com.akamai.botman.a.C(), new d(0, surface, surfaceTexture));
    }

    @Override // androidx.arch.core.util.a
    public Object apply(Object obj) {
        switch (this.a) {
            case 1:
                return androidx.camera.lifecycle.g.b;
            case 11:
                return new r((androidx.camera.lifecycle.g) obj);
            default:
                return Integer.valueOf(((b0) obj).a);
        }
    }

    @Override // androidx.compose.animation.core.v
    public float b(float f) {
        float f2;
        float f3;
        switch (this.a) {
            case 15:
                if (f < 0.36363637f) {
                    return 7.5625f * f * f;
                }
                if (f < 0.72727275f) {
                    float f4 = f - 0.54545456f;
                    f2 = 7.5625f * f4 * f4;
                    f3 = 0.75f;
                } else if (f < 0.90909094f) {
                    float f5 = f - 0.8181818f;
                    f2 = 7.5625f * f5 * f5;
                    f3 = 0.9375f;
                } else {
                    float f6 = f - 0.95454544f;
                    f2 = 7.5625f * f6 * f6;
                    f3 = 0.984375f;
                }
                return f2 + f3;
            default:
                return f;
        }
    }

    @Override // androidx.compose.runtime.h
    public void cancel() {
    }

    @Override // androidx.camera.core.s1
    public void e(androidx.camera.core.j jVar) {
    }
}
