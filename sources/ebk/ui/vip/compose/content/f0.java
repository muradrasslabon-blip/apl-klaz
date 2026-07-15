package ebk.ui.vip.compose.content;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ ebk.ui.vip.state.d0 c;

    public /* synthetic */ f0(Function1 function1, ebk.ui.vip.state.d0 d0Var, int i) {
        this.a = i;
        this.b = function1;
        this.c = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        ebk.ui.vip.state.d0 d0Var = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(d0Var.a);
                break;
            case 1:
                function1.invoke(d0Var.a);
                break;
            case 2:
                function1.invoke(d0Var.a);
                break;
            case 3:
                function1.invoke(d0Var.a);
                break;
            default:
                function1.invoke(d0Var.a);
                break;
        }
        return c0Var;
    }
}
