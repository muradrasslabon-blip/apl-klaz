package ebk.ui.vip.compose.content;

import ebk.ui.vip.vm.c1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c1 b;

    public /* synthetic */ x(c1 c1Var, int i) {
        this.a = i;
        this.b = c1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        c1 c1Var = this.b;
        switch (i) {
            case 0:
                c1Var.z2();
                break;
            case 1:
                c1Var.a3();
                break;
            case 2:
                c1Var.V5();
                break;
            case 3:
                c1Var.a3();
                break;
            default:
                c1Var.a3();
                break;
        }
        return c0Var;
    }
}
