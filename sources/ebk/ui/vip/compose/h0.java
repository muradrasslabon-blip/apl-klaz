package ebk.ui.vip.compose;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ ebk.ui.vip.state.o0 c;

    public /* synthetic */ h0(ebk.ui.vip.state.o0 o0Var, Function1 function1) {
        this.a = 2;
        this.c = o0Var;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        ebk.ui.vip.state.o0 o0Var = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(((ebk.ui.vip.state.m0) o0Var).a);
                break;
            case 1:
                function1.invoke(((ebk.ui.vip.state.n0) o0Var).a);
                break;
            case 2:
                ebk.ui.vip.state.k0 k0Var = o0Var instanceof ebk.ui.vip.state.k0 ? (ebk.ui.vip.state.k0) o0Var : null;
                if (k0Var != null) {
                    function1.invoke(k0Var.a);
                }
                break;
            case 3:
                function1.invoke(((ebk.ui.vip.state.m0) o0Var).a);
                break;
            case 4:
                function1.invoke(((ebk.ui.vip.state.n0) o0Var).a);
                break;
            default:
                function1.invoke(o0Var);
                break;
        }
        return c0Var;
    }

    public /* synthetic */ h0(Function1 function1, ebk.ui.vip.state.o0 o0Var, int i) {
        this.a = i;
        this.b = function1;
        this.c = o0Var;
    }
}
