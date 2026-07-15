package ebk.ui.auth.authentication.compose;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ebk.ui.auth.authentication.vm.u b;

    public /* synthetic */ h(ebk.ui.auth.authentication.vm.u uVar, int i) {
        this.a = i;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        ebk.ui.auth.authentication.vm.u uVar = this.b;
        switch (i) {
            case 0:
                uVar.onBackPressed();
                break;
            case 1:
                uVar.G2();
                break;
            case 2:
                uVar.X5();
                break;
            case 3:
                uVar.t1();
                break;
            case 4:
                uVar.I(ebk.ui.auth.authentication.d.STEP_2_REGISTER);
                break;
            case 5:
                uVar.I(ebk.ui.auth.authentication.d.STEP_2_LOGIN);
                break;
            case 6:
                uVar.V2();
                break;
            default:
                uVar.X5();
                break;
        }
        return c0Var;
    }
}
