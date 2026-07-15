package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 implements s1, h, kotlinx.coroutines.flow.internal.o {
    public final /* synthetic */ s1 a;

    public d1(u1 u1Var) {
        this.a = u1Var;
    }

    @Override // kotlinx.coroutines.flow.internal.o
    public final h a(kotlin.coroutines.f fVar, int i, kotlinx.coroutines.channels.a aVar) {
        return (((i < 0 || i >= 2) && i != -2) || aVar != kotlinx.coroutines.channels.a.DROP_OLDEST) ? o.w(this, fVar, i, aVar) : this;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object collect(i iVar, Continuation continuation) {
        return this.a.collect(iVar, continuation);
    }

    @Override // kotlinx.coroutines.flow.s1
    public final Object getValue() {
        return this.a.getValue();
    }
}
