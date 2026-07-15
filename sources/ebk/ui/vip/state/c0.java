package ebk.ui.vip.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {
    public final kotlinx.collections.immutable.b a;
    public final boolean b;

    public c0(kotlinx.collections.immutable.b bVar, boolean z) {
        bVar.getClass();
        this.a = bVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.n.d(this.a, c0Var.a) && this.b == c0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "VIPSellerAdsViewState(sellerAds=" + this.a + ", showMoreItemsCta=" + this.b + ")";
    }
}
