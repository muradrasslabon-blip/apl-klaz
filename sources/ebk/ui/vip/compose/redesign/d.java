package ebk.ui.vip.compose.redesign;

import ebk.ui.vip.vm.c1;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c1 b;

    public /* synthetic */ d(c1 c1Var, int i) {
        this.a = i;
        this.b = c1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        c1 c1Var = this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
                c1Var.U4(zBooleanValue);
                break;
            default:
                c1Var.U4(zBooleanValue);
                break;
        }
        return c0Var;
    }
}
