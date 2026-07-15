package ebk.ui.search2.suggestions.state;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public final String a;
    public final int b;
    public final h c;

    public i(String str, int i, h hVar) {
        str.getClass();
        hVar.getClass();
        this.a = str;
        this.b = i;
        this.c = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return n.d(this.a, iVar.a) && this.b == iVar.b && this.c == iVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + s.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.material.c.n("SearchSuggestionsToolbarState(searchFieldText=", this.a, ", searchFieldSelection=", ", toolbarAction=", this.b);
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
