package ebk.ui.user_profile.ads.composables;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends kotlin.coroutines.jvm.internal.i implements Function2 {
    public final /* synthetic */ int j;
    public final /* synthetic */ Function0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(Function0 function0, Continuation continuation, int i) {
        super(2, continuation);
        this.j = i;
        this.k = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.j) {
            case 0:
                return new w0(this.k, continuation, 0);
            default:
                return new w0(this.k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.j;
        kotlin.c0 c0Var = kotlin.c0.a;
        kotlinx.coroutines.a0 a0Var = (kotlinx.coroutines.a0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (i) {
            case 0:
                ((w0) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
            default:
                ((w0) create(a0Var, continuation)).invokeSuspend(c0Var);
                break;
        }
        return c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        kotlin.c0 c0Var = kotlin.c0.a;
        Function0 function0 = this.k;
        switch (i) {
            case 0:
                kotlin.p.n(obj);
                function0.invoke();
                break;
            default:
                kotlin.p.n(obj);
                function0.invoke();
                break;
        }
        return c0Var;
    }
}
