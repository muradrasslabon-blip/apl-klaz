package sh.calvin.reorderable;

import androidx.compose.foundation.gestures.l2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {
    public final /* synthetic */ androidx.compose.foundation.lazy.v a;
    public final /* synthetic */ l2 b;

    public a0(androidx.compose.foundation.lazy.v vVar, l2 l2Var) {
        this.a = vVar;
        this.b = l2Var;
    }

    public final long a() {
        int i = this.a.p;
        l2 l2Var = this.b;
        l2Var.getClass();
        int i2 = n0.a[l2Var.ordinal()];
        if (i2 == 1) {
            return androidx.camera.camera2.pipe.core.i.h(0, i);
        }
        if (i2 == 2) {
            return androidx.camera.camera2.pipe.core.i.h(i, 0);
        }
        androidx.transition.l0.r();
        return 0L;
    }

    public final long b() {
        int i = this.a.q;
        l2 l2Var = this.b;
        l2Var.getClass();
        int i2 = n0.a[l2Var.ordinal()];
        if (i2 == 1) {
            return androidx.camera.core.impl.utils.r.m(0, i);
        }
        if (i2 == 2) {
            return androidx.camera.core.impl.utils.r.m(i, 0);
        }
        androidx.transition.l0.r();
        return 0L;
    }
}
