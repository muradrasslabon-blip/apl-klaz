package ebk.ui.search2.srp.compose.refine;

import ebk.ui.search2.srp.entities.view.r0;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;
    public final /* synthetic */ r0 c;

    public /* synthetic */ i(Function2 function2, r0 r0Var, int i) {
        this.a = i;
        this.b = function2;
        this.c = r0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        r0 r0Var = this.c;
        Function2 function2 = this.b;
        switch (i) {
            case 0:
                if (function2 != null) {
                    function2.invoke(r0Var.a, r0Var.b);
                }
                break;
            default:
                function2.invoke(r0Var.a, r0Var.b);
                break;
        }
        return c0Var;
    }
}
