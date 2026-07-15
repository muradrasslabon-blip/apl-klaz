package io.ktor.client.plugins.api;

import io.ktor.client.plugins.y0;
import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements a0 {
    public final y0 a;
    public final kotlin.coroutines.f b;

    public h(y0 y0Var, kotlin.coroutines.f fVar) {
        y0Var.getClass();
        fVar.getClass();
        this.a = y0Var;
        this.b = fVar;
    }

    @Override // kotlinx.coroutines.a0
    public final kotlin.coroutines.f getCoroutineContext() {
        return this.b;
    }
}
