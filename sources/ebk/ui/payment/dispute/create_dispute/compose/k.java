package ebk.ui.payment.dispute.create_dispute.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements t {
    public final ebk.data.entities.models.payment.dispute.e a;

    public k(ebk.data.entities.models.payment.dispute.e eVar) {
        this.a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.a == ((k) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnDisputeResolutionOptionSelected(option=" + this.a + ")";
    }
}
