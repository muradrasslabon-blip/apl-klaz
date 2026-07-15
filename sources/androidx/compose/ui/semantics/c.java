package androidx.compose.ui.semantics;

import androidx.compose.ui.node.b1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b1 implements r {
    public final Function1 a;

    public c(Function1 function1) {
        this.a = function1;
    }

    @Override // androidx.compose.ui.semantics.r
    public final p Q0() {
        p pVar = new p();
        pVar.c = false;
        pVar.d = true;
        this.a.invoke(pVar);
        return pVar;
    }

    @Override // androidx.compose.ui.node.b1
    public final androidx.compose.ui.q c() {
        return new f(false, true, this.a);
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(androidx.compose.ui.q qVar) {
        ((f) qVar).q = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.a == ((c) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
