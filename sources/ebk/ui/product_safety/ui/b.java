package ebk.ui.product_safety.ui;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ebk.ui.product_safety.vm.e b;

    public /* synthetic */ b(ebk.ui.product_safety.vm.e eVar, int i) {
        this.a = i;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        ebk.ui.product_safety.vm.e eVar = this.b;
        switch (i) {
            case 0:
                eVar.i3();
                break;
            default:
                eVar.g0();
                break;
        }
        return c0Var;
    }
}
