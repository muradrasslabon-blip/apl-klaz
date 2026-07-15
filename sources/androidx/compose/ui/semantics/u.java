package androidx.compose.ui.semantics;

import androidx.compose.ui.node.y1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends androidx.compose.ui.q implements y1 {
    public final /* synthetic */ Function1 o;

    public u(Function1 function1) {
        this.o = function1;
    }

    @Override // androidx.compose.ui.node.y1
    public final void i(d0 d0Var) {
        this.o.invoke(d0Var);
    }
}
