package ebk.ui.search2.srp.compose.list_items.sponsored;

import ebk.ui.payment.dispute.create_dispute.compose.h0;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ f(Function1 function1, int i) {
        this.a = i;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke("ProSellerToggleWatchlistEvent");
                break;
            default:
                function1.invoke(h0.b);
                break;
        }
        return c0Var;
    }
}
