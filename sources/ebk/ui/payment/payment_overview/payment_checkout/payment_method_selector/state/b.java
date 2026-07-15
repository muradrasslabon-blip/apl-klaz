package ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.state;

import kotlin.jvm.internal.n;
import kotlinx.collections.immutable.implementations.immutableList.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final kotlinx.collections.immutable.implementations.immutableList.a a;
    public final ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.adapter.model.a b;

    public b(kotlinx.collections.immutable.implementations.immutableList.a aVar, ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.adapter.model.a aVar2) {
        aVar.getClass();
        this.a = aVar;
        this.b = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && n.d(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.adapter.model.a aVar = this.b;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "PaymentMethodSelectorViewState(availableMethods=" + this.a + ", selectedPaymentMethod=" + this.b + ")";
    }

    public b() {
        this(g.b, null);
    }
}
