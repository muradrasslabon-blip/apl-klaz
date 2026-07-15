package ebk.ui.home.compose.multiplestartpages;

import ebk.ui.home.state.c0;
import ebk.ui.home.vm.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ c0 c;

    public /* synthetic */ q(Function1 function1, c0 c0Var, int i) {
        this.a = i;
        this.b = function1;
        this.c = c0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(c0Var.a);
                return kotlin.c0.a;
            default:
                return (e0) function1.invoke(c0Var.a);
        }
    }
}
