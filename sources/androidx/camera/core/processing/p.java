package androidx.camera.core.processing;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.utils.t;
import androidx.core.util.Consumer;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Closeable {
    public final Surface b;
    public final int c;
    public final Size d;
    public final float[] e;
    public final float[] f;
    public Consumer g;
    public Executor h;
    public final androidx.concurrent.futures.l k;
    public final androidx.concurrent.futures.i l;
    public final Object a = new Object();
    public boolean i = false;
    public boolean j = false;

    public p(Surface surface, int i, Size size, androidx.camera.core.g gVar, androidx.camera.core.g gVar2) {
        float[] fArr = new float[16];
        this.e = fArr;
        float[] fArr2 = new float[16];
        this.f = fArr2;
        this.b = surface;
        this.c = i;
        this.d = size;
        a(fArr, new float[16], gVar);
        a(fArr2, new float[16], gVar2);
        androidx.concurrent.futures.i iVar = new androidx.concurrent.futures.i();
        iVar.c = new androidx.concurrent.futures.n();
        androidx.concurrent.futures.l lVar = new androidx.concurrent.futures.l(iVar);
        iVar.b = lVar;
        try {
            this.l = iVar;
            iVar.a = "SurfaceOutputImpl close future complete";
        } catch (Exception e) {
            lVar.a(e);
        }
        this.k = lVar;
    }

    public static void a(float[] fArr, float[] fArr2, androidx.camera.core.g gVar) {
        Matrix.setIdentityM(fArr, 0);
        if (gVar == null) {
            return;
        }
        Size size = gVar.a;
        boolean z = gVar.e;
        int i = gVar.d;
        coil3.svg.internal.a.O(fArr);
        coil3.svg.internal.a.N(fArr, i);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        android.graphics.Matrix matrixA = t.a(t.j(size), t.j(t.i(i, size)), i, z);
        RectF rectF = new RectF(gVar.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / r7.getWidth();
        float height = ((r7.getHeight() - rectF.height()) - rectF.top) / r7.getHeight();
        float fWidth = rectF.width() / r7.getWidth();
        float fHeight = rectF.height() / r7.getHeight();
        Matrix.translateM(fArr, 0, width, height, BitmapDescriptorFactory.HUE_RED);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        i0 i0Var = gVar.c;
        Matrix.setIdentityM(fArr2, 0);
        coil3.svg.internal.a.O(fArr2);
        if (i0Var != null) {
            androidx.core.util.e.g("Camera has no transform.", i0Var.p());
            coil3.svg.internal.a.N(fArr2, i0Var.a().c());
            if (i0Var.k()) {
                Matrix.translateM(fArr2, 0, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            try {
                if (!this.j) {
                    this.j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.l.b(null);
    }

    public final Surface d(androidx.camera.core.impl.utils.executor.d dVar, Consumer consumer) {
        boolean z;
        synchronized (this.a) {
            this.h = dVar;
            this.g = consumer;
            z = this.i;
        }
        if (z) {
            e();
        }
        return this.b;
    }

    public final void e() {
        Executor executor;
        Consumer consumer;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.a) {
            try {
                if (this.h == null || (consumer = this.g) == null) {
                    this.i = true;
                } else if (!this.j) {
                    atomicReference.set(consumer);
                    executor = this.h;
                    this.i = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new d(this, atomicReference));
            } catch (RejectedExecutionException unused) {
                androidx.camera.core.c.J(3, androidx.camera.core.c.U("SurfaceOutputImpl"));
            }
        }
    }
}
