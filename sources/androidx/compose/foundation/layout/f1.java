package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g1 b;

    public /* synthetic */ f1(g1 g1Var, int i) {
        this.a = i;
        this.b = g1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        g1 g1Var = this.b;
        androidx.compose.ui.node.d2 d2Var = (androidx.compose.ui.node.d2) obj;
        switch (i) {
            case 0:
                d2Var.getClass();
                g1 g1Var2 = (g1) d2Var;
                d3 d3Var = g1Var.p;
                if (!kotlin.jvm.internal.n.d(g1Var2.o, d3Var)) {
                    g1Var2.o = d3Var;
                    g1Var2.f1();
                }
                return androidx.compose.ui.node.c2.SkipSubtreeAndContinueTraversal;
            default:
                d2Var.getClass();
                g1Var.o = ((g1) d2Var).p;
                return Boolean.FALSE;
        }
    }
}
