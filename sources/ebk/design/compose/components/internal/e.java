package ebk.design.compose.components.internal;

import androidx.compose.runtime.b1;
import androidx.compose.ui.layout.b0;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ b1 c;

    public /* synthetic */ e(float f, b1 b1Var, int i) {
        this.a = i;
        this.b = f;
        this.c = b1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        b1 b1Var = this.c;
        float f = this.b;
        b0 b0Var = (b0) obj;
        switch (i) {
            case 0:
                b0Var.getClass();
                b1Var.setValue(Boolean.valueOf(((float) ((int) (4294967295L & b0Var.h()))) >= f));
                break;
            default:
                b0Var.getClass();
                b1Var.setValue(Boolean.valueOf(((float) ((int) (4294967295L & b0Var.h()))) >= f));
                break;
        }
        return c0Var;
    }
}
