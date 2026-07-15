package ebk.ui.payment.offer.shipping_provider_selection.state;

import ebk.ui.payment.offer.shipping_provider_selection.ShippingProviderResult;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {
    public final ShippingProviderResult a;

    public b(ShippingProviderResult shippingProviderResult) {
        this.a = shippingProviderResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a.equals(((b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DialogResult(result=" + this.a + ")";
    }
}
