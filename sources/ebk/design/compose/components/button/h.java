package ebk.design.compose.components.button;

import androidx.compose.ui.graphics.q0;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;

    public /* synthetic */ h(float f, int i) {
        this.a = i;
        this.b = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        float f = this.b;
        switch (i) {
            case 0:
                q0 q0Var = (q0) obj;
                q0Var.getClass();
                q0Var.b(f);
                break;
            case 1:
                q0 q0Var2 = (q0) obj;
                q0Var2.getClass();
                q0Var2.b(f);
                break;
            case 2:
                q0 q0Var3 = (q0) obj;
                q0Var3.getClass();
                q0Var3.b(f);
                break;
            case 3:
                ((androidx.compose.ui.unit.c) obj).getClass();
                break;
            default:
                ((androidx.compose.ui.unit.c) obj).getClass();
                break;
        }
        return new androidx.compose.ui.unit.j(((long) ((int) f)) << 32);
    }
}
