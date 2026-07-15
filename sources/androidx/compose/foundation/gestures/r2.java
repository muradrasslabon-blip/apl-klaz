package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r2 extends kotlin.coroutines.jvm.internal.i implements Function2 {
    public /* synthetic */ Object j;
    public final /* synthetic */ kotlin.jvm.internal.g0 k;
    public final /* synthetic */ float l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(kotlin.jvm.internal.g0 g0Var, float f, Continuation continuation) {
        super(2, continuation);
        this.k = g0Var;
        this.l = f;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        r2 r2Var = new r2(this.k, this.l, continuation);
        r2Var.j = obj;
        return r2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        r2 r2Var = (r2) create((t2) obj, (Continuation) obj2);
        kotlin.c0 c0Var = kotlin.c0.a;
        r2Var.invokeSuspend(c0Var);
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        kotlin.p.n(obj);
        this.k.a = ((t2) this.j).a(this.l);
        return kotlin.c0.a;
    }
}
