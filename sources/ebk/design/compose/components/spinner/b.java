package ebk.design.compose.components.spinner;

import com.airbnb.lottie.compose.i;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i b;

    public /* synthetic */ b(i iVar, int i) {
        this.a = i;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        int i = this.a;
        i iVar = this.b;
        switch (i) {
            case 0:
                fFloatValue = ((Number) iVar.getValue()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) iVar.getValue()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) iVar.getValue()).floatValue();
                break;
            case 3:
                fFloatValue = ((Number) iVar.getValue()).floatValue();
                break;
            case 4:
                fFloatValue = ((Number) iVar.getValue()).floatValue();
                break;
            default:
                fFloatValue = ((Number) iVar.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
