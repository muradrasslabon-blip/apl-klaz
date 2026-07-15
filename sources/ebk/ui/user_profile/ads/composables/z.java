package ebk.ui.user_profile.ads.composables;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ebk.ui.user_profile.public_profile.vm.q b;

    public /* synthetic */ z(ebk.ui.user_profile.public_profile.vm.q qVar, int i) {
        this.a = i;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        ebk.ui.user_profile.public_profile.vm.q qVar = this.b;
        switch (i) {
            case 0:
                qVar.W();
                break;
            default:
                qVar.K3();
                break;
        }
        return c0Var;
    }
}
