package androidx.compose.runtime;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s2 implements kotlinx.coroutines.flow.i {
    public final /* synthetic */ int a;
    public final /* synthetic */ n1 b;

    public /* synthetic */ s2(n1 n1Var, int i) {
        this.a = i;
        this.b = n1Var;
    }

    @Override // kotlinx.coroutines.flow.i
    public final Object emit(Object obj, Continuation continuation) {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        n1 n1Var = this.b;
        switch (i) {
            case 0:
                n1Var.setValue(obj);
                break;
            case 1:
                n1Var.setValue(obj);
                break;
            default:
                n1Var.setValue(obj);
                break;
        }
        return c0Var;
    }
}
