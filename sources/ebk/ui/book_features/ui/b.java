package ebk.ui.book_features.ui;

import ebk.ui.book_features.vm.m;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m b;

    public /* synthetic */ b(m mVar, int i) {
        this.a = i;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        m mVar = this.b;
        switch (i) {
            case 0:
                mVar.N5();
                break;
            case 1:
                mVar.e0();
                break;
            case 2:
                mVar.X1();
                break;
            case 3:
                mVar.m4();
                break;
            case 4:
                mVar.m4();
                break;
            case 5:
                mVar.e0();
                break;
            default:
                mVar.e0();
                break;
        }
        return c0Var;
    }
}
