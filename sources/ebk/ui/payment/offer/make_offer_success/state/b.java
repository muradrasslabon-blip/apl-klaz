package ebk.ui.payment.offer.make_offer_success.state;

import ebk.data.entities.models.payment.i6;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final i6 b;

    public b(String str, i6 i6Var) {
        str.getClass();
        i6Var.getClass();
        this.a = str;
        this.b = i6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MakeOfferSuccessDialogViewState(conversationId=" + this.a + ", paymentSource=" + this.b + ")";
    }
}
