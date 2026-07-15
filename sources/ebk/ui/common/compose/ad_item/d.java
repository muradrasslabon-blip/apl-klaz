package ebk.ui.common.compose.ad_item;

import android.view.View;
import androidx.compose.runtime.b1;
import ebk.ui.home.vm.e0;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ b1 d;
    public final /* synthetic */ b1 e;

    public /* synthetic */ d(Function0 function0, View view, b1 b1Var, b1 b1Var2, int i) {
        this.a = i;
        this.b = function0;
        this.c = view;
        this.d = b1Var;
        this.e = b1Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.e;
        b1 b1Var2 = this.d;
        View view = this.c;
        Function0 function0 = this.b;
        switch (i) {
            case 0:
                function0.invoke();
                b1Var2.setValue(Boolean.TRUE);
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                view.performHapticFeedback(1);
                break;
            default:
                e0 e0Var = (e0) function0.invoke();
                b1Var2.setValue(Boolean.TRUE);
                if (e0Var == e0.ALLOW) {
                    b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                }
                view.performHapticFeedback(1);
                break;
        }
        return c0Var;
    }
}
