package ebk.ui.watchlist.state;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final kotlinx.collections.immutable.b a;
    public final boolean b;
    public final d c;
    public final String d;
    public final b e;

    public g(kotlinx.collections.immutable.b bVar, boolean z, d dVar, String str, b bVar2) {
        bVar.getClass();
        this.a = bVar;
        this.b = z;
        this.c = dVar;
        this.d = str;
        this.e = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && this.b == gVar.b && n.d(this.c, gVar.c) && n.d(this.d, gVar.d) && n.d(this.e, gVar.e);
    }

    public final int hashCode() {
        int iE = s.e(this.a.hashCode() * 31, 31, this.b);
        d dVar = this.c;
        int iHashCode = (iE + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.e;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "WatchlistViewState(watchlist=" + this.a + ", isLoading=" + this.b + ", errorViewState=" + this.c + ", bannerMessage=" + this.d + ", compareBottomBarViewState=" + this.e + ")";
    }
}
