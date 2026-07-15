package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ p1(q1 q1Var, int i) {
        this.a = i;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        q1 q1Var = this.b;
        switch (i) {
            case 0:
                q1Var.g1();
                return kotlin.c0.a;
            case 1:
                return new androidx.compose.ui.geometry.b(q1Var.C);
            default:
                androidx.compose.ui.layout.b0 b0Var = (androidx.compose.ui.layout.b0) ((androidx.compose.runtime.o2) q1Var.A).getValue();
                return new androidx.compose.ui.geometry.b(b0Var != null ? b0Var.O(0L) : 9205357640488583168L);
        }
    }
}
