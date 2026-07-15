package ebk.ui.developer_options.kameleoon.state;

import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final List b;

    public a(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public static a a(a aVar, String str, List list, int i) {
        if ((i & 1) != 0) {
            str = aVar.a;
        }
        if ((i & 2) != 0) {
            list = aVar.b;
        }
        aVar.getClass();
        str.getClass();
        list.getClass();
        return new a(str, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && n.d(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return i.e("DevOptionsKameleoonModelState(searchQuery=", this.a, ", featureFlags=", ")", this.b);
    }
}
