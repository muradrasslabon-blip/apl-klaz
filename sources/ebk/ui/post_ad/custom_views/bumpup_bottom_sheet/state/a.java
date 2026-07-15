package ebk.ui.post_ad.custom_views.bumpup_bottom_sheet.state;

import ebk.data.entities.models.Article;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final Article a;

    public a(Article article) {
        article.getClass();
        this.a = article;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && n.d(this.a, ((a) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "BumpUpBottomSheetModelState(article=" + this.a + ")";
    }
}
