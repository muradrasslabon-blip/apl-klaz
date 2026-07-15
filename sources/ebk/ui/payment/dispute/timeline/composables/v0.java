package ebk.ui.payment.dispute.timeline.composables;

import ebk.data.entities.models.payment.dispute.o2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 implements m1 {
    public final o2 a;

    public v0(o2 o2Var) {
        this.a = o2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && this.a == ((v0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnDisputeResolutionSelectionChanged(selectedOption=" + this.a + ")";
    }
}
