package ebk.ui.user_profile.ads;

import androidx.appcompat.app.s;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    public final String a;
    public final List b;
    public final boolean c;

    public r(List list, String str, boolean z) {
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = z;
    }

    public static r a(r rVar, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            str = rVar.a;
        }
        List list = rVar.b;
        if ((i & 4) != 0) {
            z = rVar.c;
        }
        list.getClass();
        return new r(list, str, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.n.d(this.a, rVar.a) && kotlin.jvm.internal.n.d(this.b, rVar.b) && this.c == rVar.c;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.c) + s.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        return s.y(androidx.room.coroutines.f.q("UserAdsSearchFilter(query=", this.a, ", filterKeys=", ", isSearchSubmitted=", this.b), this.c, ")");
    }
}
