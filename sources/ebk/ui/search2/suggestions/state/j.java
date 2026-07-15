package ebk.ui.search2.suggestions.state;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public final i a;
    public final kotlinx.collections.immutable.b b;

    public j(i iVar, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.a = iVar;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a.equals(jVar.a) && n.d(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchSuggestionsViewState(toolbarState=" + this.a + ", listItems=" + this.b + ")";
    }
}
