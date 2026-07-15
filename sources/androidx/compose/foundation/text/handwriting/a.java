package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.node.b1;
import androidx.compose.ui.q;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class a extends b1 {
    public final Function0 a;

    public a(Function0 function0) {
        this.a = function0;
    }

    @Override // androidx.compose.ui.node.b1
    public final q c() {
        return new c(this.a);
    }

    @Override // androidx.compose.ui.node.b1
    public final void e(q qVar) {
        ((c) qVar).q = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.a == ((a) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
