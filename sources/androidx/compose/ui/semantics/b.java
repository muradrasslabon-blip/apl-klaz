package androidx.compose.ui.semantics;

import androidx.compose.ui.node.b1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends b1 implements r {
    public final boolean a;
    public final Function1 b;

    public b(Function1 function1, boolean z) {
        this.a = z;
        this.b = function1;
    }

    @Override // androidx.compose.ui.semantics.r
    public final p Q0() {
        p pVar = new p();
        pVar.c = this.a;
        this.b.invoke(pVar);
        return pVar;
    }

    @Override // androidx.compose.ui.node.b1
    public final androidx.compose.ui.q c() {
        return new f(this.a, false, this.b);
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(androidx.compose.ui.q qVar) {
        f fVar = (f) qVar;
        fVar.o = this.a;
        fVar.q = this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }
}
