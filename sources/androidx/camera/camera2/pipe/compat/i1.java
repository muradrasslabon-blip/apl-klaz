package androidx.camera.camera2.pipe.compat;

import android.content.res.TypedArray;
import android.graphics.SurfaceTexture;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.view.Surface;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i1 implements s1 {
    public final /* synthetic */ CountDownLatch a;
    public final /* synthetic */ kotlinx.atomicfu.a b;
    public final /* synthetic */ Surface c;
    public final /* synthetic */ SurfaceTexture d;

    public i1(CountDownLatch countDownLatch, kotlinx.atomicfu.a aVar, Surface surface, SurfaceTexture surfaceTexture) {
        this.a = countDownLatch;
        this.b = aVar;
        this.c = surface;
        this.d = surfaceTexture;
    }

    @Override // androidx.camera.camera2.pipe.compat.s1
    public final void c(t1 t1Var) {
        if (this.b.a()) {
            this.c.release();
            this.d.release();
        }
        this.a.countDown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.camera.camera2.pipe.compat.s1
    public final void d(t1 t1Var) throws Exception {
        boolean zIsTerminated;
        if (t1Var instanceof AutoCloseable) {
            t1Var.close();
        } else if (t1Var instanceof ExecutorService) {
            ExecutorService executorService = (ExecutorService) t1Var;
            if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                executorService.shutdown();
                boolean z = false;
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z) {
                            executorService.shutdownNow();
                            z = true;
                        }
                    }
                }
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        } else if (t1Var instanceof TypedArray) {
            ((TypedArray) t1Var).recycle();
        } else if (t1Var instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) t1Var).release();
        } else {
            if (!(t1Var instanceof MediaDrm)) {
                okhttp3.internal.f.m();
                return;
            }
            ((MediaDrm) t1Var).release();
        }
        this.a.countDown();
    }

    @Override // androidx.camera.camera2.pipe.compat.s1
    public final void h(t1 t1Var) {
        if (this.b.a()) {
            this.c.release();
            this.d.release();
        }
    }

    @Override // androidx.camera.camera2.pipe.compat.d4
    public final void a() {
    }

    @Override // androidx.camera.camera2.pipe.compat.d4
    public final void e() {
    }

    @Override // androidx.camera.camera2.pipe.compat.s1
    public final void b(t1 t1Var) {
    }

    @Override // androidx.camera.camera2.pipe.compat.s1
    public final void f(t1 t1Var) {
    }

    @Override // androidx.camera.camera2.pipe.compat.s1
    public final void g(t1 t1Var) {
    }
}
