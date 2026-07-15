package ebk.ui.payment.payment_overview.payment_checkout.usecases;

import ebk.data.entities.models.payment.PaymentAddress;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends f {
    public final PaymentAddress a;
    public final a b;

    public e(PaymentAddress paymentAddress, a aVar) {
        paymentAddress.getClass();
        aVar.getClass();
        this.a = paymentAddress;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.n.d(this.a, eVar.a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(address=" + this.a + ", addressType=" + this.b + ")";
    }
}
