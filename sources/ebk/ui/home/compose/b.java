package ebk.ui.home.compose;

import ebk.ui.home.vm.d0;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ b(d0 d0Var, int i) {
        this.a = i;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        d0 d0Var = this.b;
        switch (i) {
            case 0:
                d0Var.g1();
                break;
            case 1:
                d0Var.r0();
                break;
            case 2:
                d0Var.j4();
                break;
            case 3:
                d0Var.d1();
                break;
            case 4:
                d0Var.g1();
                break;
            default:
                d0Var.g1();
                break;
        }
        return c0Var;
    }
}
