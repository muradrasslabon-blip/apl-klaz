package ebk.ui.payment.bank_transfer_details.vm;

import ebk.data.entities.models.payment.q1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends e {
    public final q1 a;

    public c(q1 q1Var) {
        q1Var.getClass();
        this.a = q1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && n.d(this.a, ((c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SharePaymentDetails(details=" + this.a + ")";
    }
}
