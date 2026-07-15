package ebk.ui.post_ad.usecases;

import ebk.ui.post_ad.entities.CategoryPath;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public final CategoryPath b;

    static {
        ebk.ui.post_ad.entities.b bVar = CategoryPath.Companion;
    }

    public o(String str, CategoryPath categoryPath) {
        str.getClass();
        this.a = str;
        this.b = categoryPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.n.d(this.a, oVar.a) && kotlin.jvm.internal.n.d(this.b, oVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        CategoryPath categoryPath = this.b;
        return iHashCode + (categoryPath == null ? 0 : categoryPath.hashCode());
    }

    public final String toString() {
        return "CategorySuggestionsConfig(title=" + this.a + ", categoryPath=" + this.b + ")";
    }
}
