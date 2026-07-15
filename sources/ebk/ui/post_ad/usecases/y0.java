package ebk.ui.post_ad.usecases;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 {
    public final ebk.ui.post_ad.state.model.t a;
    public final Boolean b;

    public y0(ebk.ui.post_ad.state.model.t tVar, Boolean bool) {
        this.a = tVar;
        this.b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return kotlin.jvm.internal.n.d(this.a, y0Var.a) && kotlin.jvm.internal.n.d(this.b, y0Var.b);
    }

    public final int hashCode() {
        ebk.ui.post_ad.state.model.t tVar = this.a;
        int iHashCode = (tVar == null ? 0 : tVar.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "FetchBuyNowResult(buyNowState=" + this.a + ", isBuyNowSelected=" + this.b + ")";
    }
}
