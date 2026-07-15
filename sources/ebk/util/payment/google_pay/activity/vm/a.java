package ebk.util.payment.google_pay.activity.vm;

import ebk.util.payment.google_pay.entity.main.GooglePaymentRequest;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends c {
    public final GooglePaymentRequest a;

    public a(GooglePaymentRequest googlePaymentRequest) {
        googlePaymentRequest.getClass();
        this.a = googlePaymentRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && n.d(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "IsReadyToPayResult(request=" + this.a + ")";
    }
}
