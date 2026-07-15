package ebk.ui.payment.payment_overview.payment_checkout.usecases;

import ebk.data.entities.models.payment.n2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public final boolean a;
    public final n2 b;

    public p(boolean z, n2 n2Var) {
        n2Var.getClass();
        this.a = z;
        this.b = n2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a == pVar.a && this.b == pVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PreselectResult(shouldPreselect=" + this.a + ", paymentMethod=" + this.b + ")";
    }

    public /* synthetic */ p() {
        this(false, n2.UNKNOWN);
    }
}
