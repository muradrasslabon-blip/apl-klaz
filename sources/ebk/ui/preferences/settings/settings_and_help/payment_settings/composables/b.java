package ebk.ui.preferences.settings.settings_and_help.payment_settings.composables;

import ebk.data.entities.models.payment.v5;
import ebk.ui.preferences.settings.settings_and_help.payment_settings.vm.k;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k b;

    public /* synthetic */ b(k kVar, int i) {
        this.a = i;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        k kVar = this.b;
        switch (i) {
            case 0:
                kVar.x0(v5.OPP);
                break;
            case 1:
                kVar.x0(v5.ADYEN);
                break;
            default:
                kVar.x0(v5.OPP);
                break;
        }
        return c0Var;
    }
}
