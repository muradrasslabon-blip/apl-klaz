package ebk.design.examples.compose.progress_tracker;

import androidx.compose.runtime.l2;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ l2 c;

    public /* synthetic */ d(l2 l2Var, int i) {
        this.a = 3;
        this.c = l2Var;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        l2 l2Var = this.c;
        int i2 = this.b;
        switch (i) {
            case 0:
                l2Var.k(i2);
                break;
            case 1:
                l2Var.k(i2);
                break;
            case 2:
                l2Var.k(i2);
                break;
            case 3:
                if (l2Var.j() == i2) {
                    i2 = -1;
                }
                l2Var.k(i2);
                break;
            default:
                l2Var.k(i2);
                break;
        }
        return c0Var;
    }

    public /* synthetic */ d(int i, l2 l2Var, int i2) {
        this.a = i2;
        this.b = i;
        this.c = l2Var;
    }
}
