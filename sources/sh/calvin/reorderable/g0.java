package sh.calvin.reorderable;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends kotlin.coroutines.jvm.internal.i implements Function1 {
    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Continuation continuation) {
        return new g0(1, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g0 g0Var = (g0) create((Continuation) obj);
        kotlin.c0 c0Var = kotlin.c0.a;
        g0Var.invokeSuspend(c0Var);
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        kotlin.p.n(obj);
        return kotlin.c0.a;
    }
}
