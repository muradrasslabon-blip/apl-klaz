package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n1 implements b1, kotlinx.coroutines.a0 {
    public final /* synthetic */ b1 a;
    public final kotlin.coroutines.f b;

    public n1(b1 b1Var, kotlin.coroutines.f fVar) {
        this.a = b1Var;
        this.b = fVar;
    }

    @Override // kotlinx.coroutines.a0
    public final kotlin.coroutines.f getCoroutineContext() {
        return this.b;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return this.a.getValue();
    }

    @Override // androidx.compose.runtime.b1
    public final void setValue(Object obj) {
        this.a.setValue(obj);
    }
}
