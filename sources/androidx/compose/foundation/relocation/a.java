package androidx.compose.foundation.relocation;

import androidx.compose.ui.node.b1;
import androidx.compose.ui.q;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class a extends b1 {
    public final c a;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // androidx.compose.ui.node.b1
    public final q c() {
        return new e(this.a);
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(q qVar) {
        e eVar = (e) qVar;
        c cVar = eVar.o;
        if (cVar != null) {
            cVar.a.j(eVar);
        }
        c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.a.b(eVar);
        }
        eVar.o = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return n.d(this.a, ((a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
