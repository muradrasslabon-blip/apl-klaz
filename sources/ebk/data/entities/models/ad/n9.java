package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n9 {
    public static final m9 Companion = new m9();
    public final j3 a;
    public final j3 b;

    public /* synthetic */ n9(int i, j3 j3Var, j3 j3Var2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = j3Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = j3Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9)) {
            return false;
        }
        n9 n9Var = (n9) obj;
        return kotlin.jvm.internal.n.d(this.a, n9Var.a) && kotlin.jvm.internal.n.d(this.b, n9Var.b);
    }

    public final int hashCode() {
        j3 j3Var = this.a;
        int iHashCode = (j3Var == null ? 0 : j3Var.hashCode()) * 31;
        j3 j3Var2 = this.b;
        return iHashCode + (j3Var2 != null ? j3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ZsrpEnrichmentJson(locationZoomOutEnrichment=" + this.a + ", pureKeywordSearchEnrichment=" + this.b + ")";
    }
}
