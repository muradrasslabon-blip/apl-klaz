package androidx.camera.core.impl;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements v1 {
    public static final y0 b = new y0(null);
    public final androidx.camera.core.impl.utils.futures.i a;

    public y0(Object obj) {
        this.a = androidx.camera.core.impl.utils.futures.g.c(obj);
    }

    @Override // androidx.camera.core.impl.v1
    public final ListenableFuture a() {
        return this.a;
    }

    @Override // androidx.camera.core.impl.v1
    public final void b(Executor executor, u1 u1Var) {
        this.a.addListener(new androidx.activity.d(24, this, u1Var), executor);
    }

    @Override // androidx.camera.core.impl.v1
    public final void c(u1 u1Var) {
    }
}
