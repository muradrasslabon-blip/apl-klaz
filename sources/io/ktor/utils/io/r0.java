package io.ktor.utils.io;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements kotlinx.coroutines.a0 {
    public final g0 a;
    public final kotlin.coroutines.f b;

    public r0(g0 g0Var, kotlin.coroutines.f fVar) {
        fVar.getClass();
        this.a = g0Var;
        this.b = fVar;
    }

    @Override // kotlinx.coroutines.a0
    public final kotlin.coroutines.f getCoroutineContext() {
        return this.b;
    }
}
