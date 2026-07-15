package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.v;
import androidx.compose.ui.unit.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final v a;
    public final int b;
    public final k c;
    public final g1 d;

    public i(v vVar, int i, k kVar, g1 g1Var) {
        this.a = vVar;
        this.b = i;
        this.c = kVar;
        this.d = g1Var;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.c + ", coordinates=" + this.d + ')';
    }
}
