package ebk.ui.ad_comparison.compose;

import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ ebk.ui.ad_comparison.state.h c;

    public /* synthetic */ k(Function1 function1, ebk.ui.ad_comparison.state.h hVar, int i) {
        this.a = i;
        this.b = function1;
        this.c = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        ebk.ui.ad_comparison.state.h hVar = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(hVar.a);
                return c0.a;
            default:
                function1.invoke(hVar.a);
                return Boolean.TRUE;
        }
    }
}
