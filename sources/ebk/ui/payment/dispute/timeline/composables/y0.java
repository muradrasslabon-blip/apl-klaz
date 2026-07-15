package ebk.ui.payment.dispute.timeline.composables;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y0 implements m1 {
    public final ebk.ui.payment.dispute.timeline.common.d a;

    public y0(ebk.ui.payment.dispute.timeline.common.d dVar) {
        dVar.getClass();
        this.a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y0) && this.a == ((y0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnItemProblemOptionSelected(option=" + this.a + ")";
    }
}
