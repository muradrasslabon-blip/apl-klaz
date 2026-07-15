package androidx.camera.lifecycle;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.b0;
import androidx.lifecycle.o0;
import androidx.lifecycle.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b0 {
    public final f a;
    public final LifecycleOwner b;

    public e(LifecycleOwner lifecycleOwner, f fVar) {
        this.b = lifecycleOwner;
        this.a = fVar;
    }

    @o0(t.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.a.m(lifecycleOwner);
    }

    @o0(t.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.a.g(lifecycleOwner);
    }

    @o0(t.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        this.a.h(lifecycleOwner);
    }
}
