package ebk.ui.user_profile.ads.state;

import ebk.ui.custom_views.EBKEmptyView;
import ebk.ui.user_profile.ads.r;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends i {
    public final EBKEmptyView.a a;
    public final r b;

    public g(EBKEmptyView.a aVar, r rVar) {
        aVar.getClass();
        this.a = aVar;
        this.b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a == gVar.a && n.d(this.b, gVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        r rVar = this.b;
        return iHashCode + (rVar == null ? 0 : rVar.hashCode());
    }

    public final String toString() {
        return "Error(viewType=" + this.a + ", searchFilter=" + this.b + ")";
    }
}
