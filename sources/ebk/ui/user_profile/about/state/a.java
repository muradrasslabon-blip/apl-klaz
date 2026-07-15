package ebk.ui.user_profile.about.state;

import ebk.data.entities.models.store.Store;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final Store a;
    public final List b;

    public a(Store store, List list) {
        list.getClass();
        this.a = store;
        this.b = list;
    }

    public static a a(a aVar, Store store, List list, int i) {
        if ((i & 1) != 0) {
            store = aVar.a;
        }
        if ((i & 2) != 0) {
            list = aVar.b;
        }
        aVar.getClass();
        list.getClass();
        return new a(store, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b);
    }

    public final int hashCode() {
        Store store = this.a;
        return this.b.hashCode() + ((store == null ? 0 : store.hashCode()) * 31);
    }

    public final String toString() {
        return "PublicProfileAboutModelState(store=" + this.a + ", returnsRevocationDocuments=" + this.b + ")";
    }
}
