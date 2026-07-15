package ebk.ui.article_page.state;

import androidx.camera.camera2.adapter.b0;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final List a;
    public final ebk.ui.article_page.e b;
    public final String c;

    public a(List list, ebk.ui.article_page.e eVar, String str) {
        list.getClass();
        eVar.getClass();
        this.a = list;
        this.b = eVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b == aVar.b && this.c.equals(aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArticlePageState(articleItems=");
        sb.append(this.a);
        sb.append(", articleType=");
        sb.append(this.b);
        sb.append(", date=");
        return b0.d(this.c, ")", sb);
    }
}
