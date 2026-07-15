package ebk.ui.saved_searches.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final Boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final List e;

    public a(Boolean bool, int i, boolean z, boolean z2, List list) {
        list.getClass();
        this.a = bool;
        this.b = i;
        this.c = z;
        this.d = z2;
        this.e = list;
    }

    public static a a(a aVar, Boolean bool, int i, boolean z, List list, int i2) {
        if ((i2 & 1) != 0) {
            bool = aVar.a;
        }
        Boolean bool2 = bool;
        if ((i2 & 2) != 0) {
            i = aVar.b;
        }
        int i3 = i;
        boolean z2 = (i2 & 4) != 0 ? aVar.c : true;
        if ((i2 & 8) != 0) {
            z = aVar.d;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            list = aVar.e;
        }
        List list2 = list;
        aVar.getClass();
        list2.getClass();
        return new a(bool2, i3, z2, z3, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && n.d(this.e, aVar.e);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        return this.e.hashCode() + s.e(s.e(s.c(this.b, (bool == null ? 0 : bool.hashCode()) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedSearchesModelState(isLoading=");
        sb.append(this.a);
        sb.append(", savedSearchId=");
        sb.append(this.b);
        sb.append(", isEmptyViewShowingForException=");
        i.C(sb, this.c, ", isRemoveItemConfirmationDialogShowing=", this.d, ", savedSearches=");
        return s.w(sb, this.e, ")");
    }
}
