package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l2 extends w {
    public static final l2 b = new l2();

    @Override // kotlinx.coroutines.w
    public final void S(kotlin.coroutines.f fVar, Runnable runnable) {
        p2 p2Var = (p2) fVar.get(p2.b);
        if (p2Var != null) {
            p2Var.a = true;
        } else {
            UjDApXYJO.a.i("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // kotlinx.coroutines.w
    public final w Y(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.w
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
