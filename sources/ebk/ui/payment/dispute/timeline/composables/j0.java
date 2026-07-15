package ebk.ui.payment.dispute.timeline.composables;

import ebk.data.entities.models.payment.dispute.v1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements m1 {
    public final v1 a;

    public j0(v1 v1Var) {
        v1Var.getClass();
        this.a = v1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && this.a == ((j0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnClarifyTheIssueClicked(contextType=" + this.a + ")";
    }
}
