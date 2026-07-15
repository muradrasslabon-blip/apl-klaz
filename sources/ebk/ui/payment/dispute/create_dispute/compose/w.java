package ebk.ui.payment.dispute.create_dispute.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements a0 {
    public final ebk.ui.payment.dispute.create_dispute.model.b a;
    public final String b;

    public w(ebk.ui.payment.dispute.create_dispute.model.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        this.a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.n.d(this.a, wVar.a) && kotlin.jvm.internal.n.d(this.b, wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnCustomRefundAmountChanged(option=" + this.a + ", amount=" + this.b + ")";
    }
}
