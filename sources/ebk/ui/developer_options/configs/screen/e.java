package ebk.ui.developer_options.configs.screen;

import androidx.compose.runtime.b1;
import ebk.ui.developer_options.configs.state.k;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ e(b1 b1Var, int i) {
        this.a = i;
        this.b = b1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.b;
        switch (i) {
            case 0:
                k kVar = (k) obj;
                kVar.getClass();
                b1Var.setValue(kVar);
                break;
            default:
                ((coil3.compose.e) obj).getClass();
                b1Var.setValue(Boolean.TRUE);
                break;
        }
        return c0Var;
    }
}
