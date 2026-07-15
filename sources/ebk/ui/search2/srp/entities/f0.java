package ebk.ui.search2.srp.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {
    public final int a;
    public final de.kleinanzeigen.liberty.pro_seller_rendering.model.d b;

    public f0(int i, de.kleinanzeigen.liberty.pro_seller_rendering.model.d dVar) {
        dVar.getClass();
        this.a = i;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.a == f0Var.a && kotlin.jvm.internal.n.d(this.b, f0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SRPProSellerAds(position=" + this.a + ", adData=" + this.b + ")";
    }
}
