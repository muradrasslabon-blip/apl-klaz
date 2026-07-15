package ebk.ui.search2.srp.vm;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ b0(Function2 function2, Function0 function0, int i) {
        this.a = i;
        this.b = function2;
        this.c = function0;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object emit(Object obj, Continuation continuation) {
        int i = this.a;
        Function0 function0 = this.c;
        Function2 function2 = this.b;
        kotlin.c0 c0Var = kotlin.c0.a;
        switch (i) {
            case 0:
                ebk.util.r rVar = (ebk.util.r) obj;
                if (rVar instanceof ebk.util.q) {
                    Object objInvoke = function2.invoke(((ebk.util.q) rVar).a, continuation);
                    if (objInvoke == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED) {
                    }
                } else if (rVar instanceof ebk.util.o) {
                    function0.invoke();
                }
                break;
            default:
                ebk.util.r rVar2 = (ebk.util.r) obj;
                if (rVar2 instanceof ebk.util.q) {
                    Object objInvoke2 = function2.invoke(((ebk.util.q) rVar2).a, continuation);
                    if (objInvoke2 == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED) {
                    }
                    break;
                } else if ((rVar2 instanceof ebk.util.o) && function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
        return c0Var;
    }
}
