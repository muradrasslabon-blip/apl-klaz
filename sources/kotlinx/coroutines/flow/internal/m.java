package kotlinx.coroutines.flow.internal;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements kotlin.coroutines.f {
    public final /* synthetic */ kotlin.coroutines.f a;
    public final Throwable b;

    public m(kotlin.coroutines.f fVar, Throwable th) {
        this.a = fVar;
        this.b = th;
    }

    @Override // kotlin.coroutines.f
    public final Object fold(Object obj, Function2 function2) {
        return this.a.fold(obj, function2);
    }

    @Override // kotlin.coroutines.f
    public final kotlin.coroutines.d get(kotlin.coroutines.e eVar) {
        return this.a.get(eVar);
    }

    @Override // kotlin.coroutines.f
    public final kotlin.coroutines.f minusKey(kotlin.coroutines.e eVar) {
        return this.a.minusKey(eVar);
    }

    @Override // kotlin.coroutines.f
    public final kotlin.coroutines.f plus(kotlin.coroutines.f fVar) {
        return this.a.plus(fVar);
    }
}
