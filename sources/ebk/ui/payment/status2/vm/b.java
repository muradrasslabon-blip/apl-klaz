package ebk.ui.payment.status2.vm;

import ebk.data.entities.models.payment.StatusAction;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements d {
    public final int a;
    public final StatusAction b;

    public b(int i, StatusAction statusAction) {
        this.a = i;
        this.b = statusAction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ShowRejectOfferConfirmationDialog(messageResId=" + this.a + ", statusAction=" + this.b + ")";
    }
}
