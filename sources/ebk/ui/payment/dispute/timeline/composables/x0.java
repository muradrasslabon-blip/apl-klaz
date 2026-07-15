package ebk.ui.payment.dispute.timeline.composables;

import ebk.ui.payment.dispute.timeline.state.z1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 implements m1 {
    public final z1 a;

    public x0(z1 z1Var) {
        this.a = z1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x0) && this.a.equals(((x0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnEditTrackingNumberClicked(context=" + this.a + ")";
    }
}
