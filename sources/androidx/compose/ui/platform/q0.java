package androidx.compose.ui.platform;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends kotlinx.coroutines.w {
    public static final kotlin.r l = new kotlin.r(j0.h);
    public static final androidx.camera.core.impl.utils.f m = new androidx.camera.core.impl.utils.f(4);
    public final Choreographer b;
    public final Handler c;
    public boolean h;
    public boolean i;
    public final androidx.compose.runtime.f k;
    public final Object d = new Object();
    public final kotlin.collections.m e = new kotlin.collections.m();
    public ArrayList f = new ArrayList();
    public ArrayList g = new ArrayList();
    public final p0 j = new p0(this);

    public q0(Choreographer choreographer, Handler handler) {
        this.b = choreographer;
        this.c = handler;
        this.k = new androidx.compose.runtime.f(choreographer, this);
    }

    public static final void Z(q0 q0Var) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (q0Var.d) {
                kotlin.collections.m mVar = q0Var.e;
                runnable = (Runnable) (mVar.isEmpty() ? null : mVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (q0Var.d) {
                    kotlin.collections.m mVar2 = q0Var.e;
                    runnable = (Runnable) (mVar2.isEmpty() ? null : mVar2.removeFirst());
                }
            }
            synchronized (q0Var.d) {
                if (q0Var.e.isEmpty()) {
                    z = false;
                    q0Var.h = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // kotlinx.coroutines.w
    public final void S(kotlin.coroutines.f fVar, Runnable runnable) {
        synchronized (this.d) {
            this.e.addLast(runnable);
            if (!this.h) {
                this.h = true;
                this.c.post(this.j);
                if (!this.i) {
                    this.i = true;
                    this.b.postFrameCallback(this.j);
                }
            }
        }
    }
}
