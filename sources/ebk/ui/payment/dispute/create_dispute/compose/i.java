package ebk.ui.payment.dispute.create_dispute.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements t {
    public final long a;

    public i(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.a == ((i) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return androidx.compose.material.c.h("OnDiscountPercentageSelected(discountAmountInEuroCents=", ")", this.a);
    }
}
