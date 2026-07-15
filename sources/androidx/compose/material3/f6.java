package androidx.compose.material3;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f6 extends kotlin.coroutines.jvm.internal.i implements kotlin.jvm.functions.n {
    public /* synthetic */ float j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(Function1 function1, Continuation continuation) {
        super(3, continuation);
        this.k = function1;
    }

    @Override // kotlin.jvm.functions.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        f6 f6Var = new f6(this.k, (Continuation) obj3);
        f6Var.j = fFloatValue;
        kotlin.c0 c0Var = kotlin.c0.a;
        f6Var.invokeSuspend(c0Var);
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        kotlin.p.n(obj);
        this.k.invoke(new Float(this.j));
        return kotlin.c0.a;
    }
}
