package ebk.ui.payment.transaction_overview.composables;

import androidx.compose.runtime.b1;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ h(b1 b1Var, int i) {
        this.a = i;
        this.b = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.b;
        switch (i) {
            case 0:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 1:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 2:
                b1Var.setValue(null);
                break;
            case 3:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            case 4:
                b1Var.setValue(null);
                break;
            case 5:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            case 6:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 7:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 8:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 9:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 10:
                b1Var.setValue(Boolean.TRUE);
                break;
            case 11:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            case 12:
                b1Var.setValue(Boolean.FALSE);
                break;
            case 13:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
            default:
                b1Var.setValue(Boolean.valueOf(!((Boolean) b1Var.getValue()).booleanValue()));
                break;
        }
        return c0Var;
    }
}
