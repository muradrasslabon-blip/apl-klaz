package ebk.ui.payment.pudo.compose;

import androidx.compose.animation.i0;
import androidx.compose.runtime.Composer;
import kotlin.c0;
import kotlin.jvm.functions.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements n {
    public final /* synthetic */ int a;
    public final /* synthetic */ ebk.ui.payment.pudo.state.h b;

    public /* synthetic */ d(ebk.ui.payment.pudo.state.h hVar, int i) {
        this.a = i;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        c0 c0Var = c0.a;
        ebk.ui.payment.pudo.state.h hVar = this.b;
        i0 i0Var = (i0) obj;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        switch (i) {
            case 0:
                i0Var.getClass();
                a.h(hVar.h, null, composer, 0);
                break;
            default:
                i0Var.getClass();
                a.h(hVar.h, null, composer, 0);
                break;
        }
        return c0Var;
    }
}
