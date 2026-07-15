package ebk.ui.common.compose;

import androidx.compose.ui.focus.FocusRequester;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 {
    public final androidx.compose.foundation.relocation.c a;
    public final FocusRequester b;

    public q1(androidx.compose.foundation.relocation.c cVar, FocusRequester focusRequester) {
        cVar.getClass();
        focusRequester.getClass();
        this.a = cVar;
        this.b = focusRequester;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return kotlin.jvm.internal.n.d(this.a, q1Var.a) && kotlin.jvm.internal.n.d(this.b, q1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Requester(bringIntoViewRequester=" + this.a + ", focusRequester=" + this.b + ")";
    }
}
