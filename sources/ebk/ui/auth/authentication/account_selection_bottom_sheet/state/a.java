package ebk.ui.auth.authentication.account_selection_bottom_sheet.state;

import androidx.appcompat.app.s;
import androidx.room.coroutines.f;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final int b;
    public final List c;
    public final List d;
    public final List e;

    public a(String str, int i, List list, List list2, List list3, int i2) {
        int i3 = i2 & 4;
        g0 g0Var = g0.a;
        list = i3 != 0 ? g0Var : list;
        list2 = (i2 & 8) != 0 ? g0Var : list2;
        list3 = (i2 & 16) != 0 ? g0Var : list3;
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = list;
        this.d = list2;
        this.e = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b == aVar.b && this.c.equals(aVar.c) && this.d.equals(aVar.d) && this.e.equals(aVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + s.d(s.d(s.c(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.material.c.n("AccountSelectionHintViewState(title=", this.a, ", description=", ", clickableText=", this.b);
        f.C(sbN, this.c, ", boldText=", this.d, ", urls=");
        return s.w(sbN, this.e, ")");
    }
}
