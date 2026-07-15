package ebk.ui.followers.state;

import androidx.appcompat.app.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final Boolean a;
    public final List b;
    public final List c;

    public b(Boolean bool, List list, List list2) {
        this.a = bool;
        this.b = list;
        this.c = list2;
    }

    public static b a(b bVar, ArrayList arrayList, ArrayList arrayList2, int i) {
        Boolean bool = bVar.a;
        List list = arrayList;
        if ((i & 2) != 0) {
            list = bVar.b;
        }
        List list2 = arrayList2;
        if ((i & 4) != 0) {
            list2 = bVar.c;
        }
        list.getClass();
        list2.getClass();
        return new b(bool, list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && n.d(this.b, bVar.b) && n.d(this.c, bVar.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        return this.c.hashCode() + s.d((bool == null ? 0 : bool.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FollowersViewState(isLoading=");
        sb.append(this.a);
        sb.append(", following=");
        sb.append(this.b);
        sb.append(", followers=");
        return s.w(sb, this.c, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b() {
        g0 g0Var = g0.a;
        this(null, g0Var, g0Var);
    }
}
