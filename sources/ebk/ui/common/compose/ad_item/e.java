package ebk.ui.common.compose.ad_item;

import androidx.compose.runtime.b1;
import com.airbnb.lottie.compose.i;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i b;
    public final /* synthetic */ b1 c;

    public /* synthetic */ e(i iVar, b1 b1Var, int i) {
        this.a = i;
        this.b = iVar;
        this.c = b1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fI;
        int i = this.a;
        b1 b1Var = this.c;
        i iVar = this.b;
        switch (i) {
            case 0:
                float fI2 = iVar.i();
                if (0.95f <= fI2 && fI2 <= 0.99f) {
                    b1Var.setValue(Boolean.FALSE);
                }
                fI = iVar.i();
                break;
            default:
                float fI3 = iVar.i();
                if (0.95f <= fI3 && fI3 <= 0.99f) {
                    b1Var.setValue(Boolean.FALSE);
                }
                fI = iVar.i();
                break;
        }
        return Float.valueOf(fI);
    }
}
