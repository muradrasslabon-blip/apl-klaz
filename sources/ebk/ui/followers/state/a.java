package ebk.ui.followers.state;

import androidx.appcompat.app.s;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Boolean a;
    public final List b;
    public final List c;

    public a(Boolean bool, List list, List list2) {
        this.a = bool;
        this.b = list;
        this.c = list2;
    }

    public static a a(a aVar, List list, List list2, int i) {
        Boolean bool = Boolean.FALSE;
        if ((i & 1) != 0) {
            bool = aVar.a;
        }
        if ((i & 2) != 0) {
            list = aVar.b;
        }
        if ((i & 4) != 0) {
            list2 = aVar.c;
        }
        aVar.getClass();
        return new a(bool, list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && n.d(this.c, aVar.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.c;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FollowersModelState(isLoading=");
        sb.append(this.a);
        sb.append(", following=");
        sb.append(this.b);
        sb.append(", followers=");
        return s.w(sb, this.c, ")");
    }
}
