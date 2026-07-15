package ebk.ui.payment.dispute.create_dispute.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements t {
    public final ebk.data.entities.models.payment.dispute.j0 a;

    public l(ebk.data.entities.models.payment.dispute.j0 j0Var) {
        j0Var.getClass();
        this.a = j0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && kotlin.jvm.internal.n.d(this.a, ((l) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnDisputeSubTypeSelected(disputeSubType=" + this.a + ")";
    }
}
