package ebk.ui.home.compose.multiplestartpages;

import ebk.ui.home.vm.d0;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0 b;
    public final /* synthetic */ ebk.ui.home.state.u c;

    public /* synthetic */ s(d0 d0Var, ebk.ui.home.state.u uVar, int i) {
        this.a = i;
        this.b = d0Var;
        this.c = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        ebk.ui.home.state.u uVar = this.c;
        d0 d0Var = this.b;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                d0Var.W0(str, uVar.g);
                break;
            case 1:
                str.getClass();
                d0Var.W0(str, uVar.g);
                break;
            case 2:
                str.getClass();
                break;
            case 3:
                str.getClass();
                d0Var.Q5(str, uVar.g);
                break;
            case 4:
                str.getClass();
                d0Var.W0(str, uVar.g);
                break;
            case 5:
                str.getClass();
                break;
            default:
                str.getClass();
                break;
        }
        return d0Var.s3(str, uVar.g);
    }
}
