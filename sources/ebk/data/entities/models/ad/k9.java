package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k9 {
    public final g3 a;
    public final g3 b;

    public k9(g3 g3Var, g3 g3Var2) {
        this.a = g3Var;
        this.b = g3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9)) {
            return false;
        }
        k9 k9Var = (k9) obj;
        return kotlin.jvm.internal.n.d(this.a, k9Var.a) && kotlin.jvm.internal.n.d(this.b, k9Var.b);
    }

    public final int hashCode() {
        g3 g3Var = this.a;
        int iHashCode = (g3Var == null ? 0 : g3Var.hashCode()) * 31;
        g3 g3Var2 = this.b;
        return iHashCode + (g3Var2 != null ? g3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ZsrpEnrichment(locationZoomOutEnrichment=" + this.a + ", pureKeywordSearchEnrichment=" + this.b + ")";
    }
}
