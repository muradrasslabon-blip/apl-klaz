package ebk.ui.payment.buy_now.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final b a;
    public final d b;
    public final a c;

    public c(b bVar, d dVar, a aVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = dVar;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b.equals(cVar.b) && this.c.equals(cVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BuyNowConfirmationViewState(currentScreen=" + this.a + ", sellerState=" + this.b + ", buyerState=" + this.c + ")";
    }
}
