package ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.ui;

import androidx.compose.runtime.b1;
import androidx.compose.ui.focus.d0;
import kotlin.c0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b1 c;

    public /* synthetic */ c(String str, b1 b1Var, int i) {
        this.a = i;
        this.b = str;
        this.c = b1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.c;
        String str = this.b;
        d0 d0Var = (d0) obj;
        d0Var.getClass();
        switch (i) {
            case 0:
                if (d0Var.b() && n.d((String) b1Var.getValue(), str)) {
                    b1Var.setValue("");
                }
                break;
            default:
                if (d0Var.b() && n.d((String) b1Var.getValue(), str)) {
                    b1Var.setValue("");
                }
                break;
        }
        return c0Var;
    }
}
