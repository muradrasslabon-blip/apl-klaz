package ebk.ui.developer_options.ab_tests.screen;

import ebk.data.entities.models.abtest.g;
import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ g c;

    public /* synthetic */ c(Function1 function1, g gVar, int i) {
        this.a = i;
        this.b = function1;
        this.c = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        g gVar = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(gVar.a);
                break;
            default:
                function1.invoke(gVar.a);
                break;
        }
        return c0Var;
    }
}
