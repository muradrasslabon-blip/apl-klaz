package ebk.data.entities.models.ad;

import ebk.data.entities.models.search.SearchModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g3 {
    public final int a;
    public final SearchModel b;
    public final ArrayList c;

    public g3(int i, SearchModel searchModel, ArrayList arrayList) {
        searchModel.getClass();
        this.a = i;
        this.b = searchModel;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g3)) {
            return false;
        }
        g3 g3Var = (g3) obj;
        return this.a == g3Var.a && kotlin.jvm.internal.n.d(this.b, g3Var.b) && this.c.equals(g3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Enrichment(numberOfTotalAds=" + this.a + ", searchModel=" + this.b + ", ads=" + this.c + ")";
    }
}
