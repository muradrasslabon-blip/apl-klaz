package ebk.ui.payment.dispute.timeline.composables;

import ebk.ui.payment.dispute.timeline.state.z1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements m1 {
    public final z1 a;
    public final boolean b;

    public k0(z1 z1Var, boolean z) {
        z1Var.getClass();
        this.a = z1Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return kotlin.jvm.internal.n.d(this.a, k0Var.a) && this.b == k0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnConfirmReturnShipmentClicked(context=" + this.a + ", isEditMode=" + this.b + ")";
    }
}
