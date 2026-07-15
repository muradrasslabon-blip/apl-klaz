package ebk.design.examples.compose.badges;

import androidx.compose.runtime.l2;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l2 b;

    public /* synthetic */ c(l2 l2Var, int i) {
        this.a = i;
        this.b = l2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        l2 l2Var = this.b;
        switch (i) {
            case 0:
                l2Var.k(l2Var.j() + 1);
                break;
            case 1:
                l2Var.k(0);
                break;
            case 2:
                l2Var.k(1);
                break;
            case 3:
                l2Var.k(2);
                break;
            case 4:
                l2Var.k(3);
                break;
            case 5:
                l2Var.k(4);
                break;
            default:
                if (l2Var.j() > 0) {
                    l2Var.k(l2Var.j() - 1);
                }
                break;
        }
        return c0Var;
    }
}
