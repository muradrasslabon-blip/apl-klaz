package ebk.ui.payment.dispute.timeline.item_send.state;

import ebk.data.entities.models.payment.dispute.r2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final r2 a;
    public final String b;

    public f(r2 r2Var, String str) {
        r2Var.getClass();
        this.a = r2Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShippingProviderEntry(carrier=" + this.a + ", name=" + this.b + ")";
    }
}
