package ebk.ui.payment.status.adapter.mapper;

import ebk.ui.payment.k;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {
    public final ebk.data.entities.models.status.a b;

    public d(ebk.data.entities.models.status.a aVar) {
        super(k.PaymentStatus);
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && n.d(this.b, ((d) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "PaymentStatusSection(paymentData=" + this.b + ")";
    }
}
