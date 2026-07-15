package ebk.util.payment.adyen.data;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final com.adyen.checkout.sessions.core.a a;

    public a(com.adyen.checkout.sessions.core.a aVar) {
        this.a = aVar;
    }

    public final String a() {
        return this.a.a.getId();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.a.equals(((a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AdyenCheckoutSession(checkoutSession=" + this.a + ")";
    }
}
