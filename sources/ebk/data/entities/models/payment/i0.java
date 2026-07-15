package ebk.data.entities.models.payment;

import ebk.util.payment.google_pay.entity.PaymentDataResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i0 {
    public static final h0 Companion = new h0();
    public final PaymentDataResponse.PaymentMethodData.AssuranceDetails a;
    public final String b;

    public /* synthetic */ i0(int i, PaymentDataResponse.PaymentMethodData.AssuranceDetails assuranceDetails, String str) {
        this.a = (i & 1) == 0 ? new PaymentDataResponse.PaymentMethodData.AssuranceDetails(false, false) : assuranceDetails;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.n.d(this.a, i0Var.a) && kotlin.jvm.internal.n.d(this.b, i0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GooglePayTransactionInformation(assuranceDetails=" + this.a + ", paymentTokenData=" + this.b + ")";
    }

    public i0(PaymentDataResponse.PaymentMethodData.AssuranceDetails assuranceDetails, String str) {
        assuranceDetails.getClass();
        str.getClass();
        this.a = assuranceDetails;
        this.b = str;
    }
}
