package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends v implements a0 {
    public final Lifecycle a;
    public final kotlin.coroutines.f b;

    public x(Lifecycle lifecycle, kotlin.coroutines.f fVar) {
        fVar.getClass();
        this.a = lifecycle;
        this.b = fVar;
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            kotlinx.coroutines.b0.h(fVar, null);
        }
    }

    @Override // androidx.lifecycle.a0
    public final void e(LifecycleOwner lifecycleOwner, t tVar) {
        Lifecycle lifecycle = this.a;
        if (lifecycle.b().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            lifecycle.c(this);
            kotlinx.coroutines.b0.h(this.b, null);
        }
    }

    @Override // kotlinx.coroutines.a0
    public final kotlin.coroutines.f getCoroutineContext() {
        return this.b;
    }
}
