package ebk.ui.payment.accept_buyer_offer.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final boolean a;
    public final a b;
    public final b c;
    public final c d;

    public d(boolean z, a aVar, b bVar, c cVar) {
        this.a = z;
        this.b = aVar;
        this.c = bVar;
        this.d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b.equals(dVar.b) && this.c.equals(dVar.c) && this.d.equals(dVar.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AcceptBuyerOfferBottomSheetViewState(isLoading=" + this.a + ", pricing=" + this.b + ", shipping=" + this.c + ", terms=" + this.d + ")";
    }
}
