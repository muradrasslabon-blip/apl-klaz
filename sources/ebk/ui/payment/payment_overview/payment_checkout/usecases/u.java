package ebk.ui.payment.payment_overview.payment_checkout.usecases;

import ebk.ui.payment.pudo.domain.PudoLocation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends v {
    public final PudoLocation a;

    public u(PudoLocation pudoLocation) {
        this.a = pudoLocation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.a.equals(((u) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(location=" + this.a + ")";
    }
}
