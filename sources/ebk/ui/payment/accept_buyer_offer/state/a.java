package ebk.ui.payment.accept_buyer_offer.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public a(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + s.e(s.e(s.c(this.c, s.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbU = g1.u("AcceptBuyerOfferBottomSheetPricingViewState(totalAmountInEuroCent=", this.a, ", itemPriceInEuroCent=", this.b, ", shippingCostInEuroCent=");
        i.x(sbU, this.c, ", isShippingCostIncluded=", this.d, ", shouldShowOfferedPrice=");
        return com.google.android.exoplayer2.metadata.icy.b.p(sbU, this.e, ", shouldShowShippingCost=", this.f, ")");
    }
}
