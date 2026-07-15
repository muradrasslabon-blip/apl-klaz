package ebk.data.entities.models.ad;

import ebk.data.entities.models.search.SearchModel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j3 {
    public static final i3 Companion = new i3();
    public static final kotlin.h[] e = {null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new c0(24))};
    public final boolean a;
    public final SearchModel b;
    public final int c;
    public final List d;

    public /* synthetic */ j3(int i, boolean z, SearchModel searchModel, int i2, List list) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = new SearchModel(null, null, 0, null, 0, null, null, null, null, false, null, null, 524287);
        } else {
            this.b = searchModel;
        }
        if ((i & 4) == 0) {
            this.c = 0;
        } else {
            this.c = i2;
        }
        this.d = (i & 8) == 0 ? kotlin.collections.g0.a : list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        return this.a == j3Var.a && kotlin.jvm.internal.n.d(this.b, j3Var.b) && this.c == j3Var.c && kotlin.jvm.internal.n.d(this.d, j3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.appcompat.app.s.c(this.c, (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "EnrichmentJson(enrichmentPossible=" + this.a + ", searchModel=" + this.b + ", totalNumberOfAds=" + this.c + ", ads=" + this.d + ")";
    }
}
