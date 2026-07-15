package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public Lifecycle.State a;
    public a0 b;

    public final void a(LifecycleOwner lifecycleOwner, t tVar) {
        Lifecycle.State stateA = tVar.a();
        Lifecycle.State state = this.a;
        state.getClass();
        if (stateA != null && stateA.compareTo(state) < 0) {
            state = stateA;
        }
        this.a = state;
        this.b.e(lifecycleOwner, tVar);
        this.a = stateA;
    }
}
