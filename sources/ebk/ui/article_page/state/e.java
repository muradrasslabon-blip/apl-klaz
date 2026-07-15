package ebk.ui.article_page.state;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final kotlinx.collections.immutable.b a;

    public e(kotlinx.collections.immutable.implementations.immutableList.a aVar) {
        this.a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && n.d(this.a, ((e) obj).a);
    }

    public final int hashCode() {
        kotlinx.collections.immutable.b bVar = this.a;
        return (bVar == null ? 0 : bVar.hashCode()) * 31;
    }

    public final String toString() {
        return "ArticleParagraphDescription(styledDescription=" + this.a + ", clickableParts=null)";
    }
}
