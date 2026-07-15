package ebk.ui.user_profile.ads.state;

import ebk.ui.user_profile.ads.r;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends i {
    public final boolean a;
    public final r b;
    public final ebk.ui.user_profile.profile_gallery.c c;
    public final List d;

    public f(boolean z, r rVar, ebk.ui.user_profile.profile_gallery.c cVar, List list) {
        list.getClass();
        this.a = z;
        this.b = rVar;
        this.c = cVar;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && n.d(this.b, fVar.b) && n.d(this.c, fVar.c) && n.d(this.d, fVar.d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        r rVar = this.b;
        int iHashCode2 = (iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31;
        ebk.ui.user_profile.profile_gallery.c cVar = this.c;
        return this.d.hashCode() + ((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AdsList(hasMoreAds=" + this.a + ", searchFilter=" + this.b + ", gallery=" + this.c + ", ads=" + this.d + ")";
    }
}
