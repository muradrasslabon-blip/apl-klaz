package androidx.compose.ui.platform;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ q0 a;

    public p0(q0 q0Var) {
        this.a = q0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a.c.removeCallbacks(this);
        q0.Z(this.a);
        q0 q0Var = this.a;
        synchronized (q0Var.d) {
            if (q0Var.i) {
                q0Var.i = false;
                ArrayList arrayList = q0Var.f;
                q0Var.f = q0Var.g;
                q0Var.g = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0.Z(this.a);
        q0 q0Var = this.a;
        synchronized (q0Var.d) {
            if (q0Var.f.isEmpty()) {
                q0Var.b.removeFrameCallback(this);
                q0Var.i = false;
            }
        }
    }
}
