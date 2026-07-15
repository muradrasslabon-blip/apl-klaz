package ebk.ui.book_features.availability_radius.screen;

import androidx.compose.runtime.b1;
import ebk.ui.vip.state.t;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ b1 c;

    public /* synthetic */ c(Function1 function1, b1 b1Var, int i) {
        this.a = i;
        this.b = function1;
        this.c = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(Double.valueOf(((t) b1Var.getValue()).c));
                break;
            case 1:
                function1.invoke((String) b1Var.getValue());
                break;
            case 2:
                function1.invoke((String) b1Var.getValue());
                break;
            case 3:
                function1.invoke((String) b1Var.getValue());
                break;
            case 4:
                function1.invoke((String) b1Var.getValue());
                break;
            default:
                function1.invoke((String) b1Var.getValue());
                break;
        }
        return c0Var;
    }
}
