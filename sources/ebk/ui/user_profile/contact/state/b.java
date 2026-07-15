package ebk.ui.user_profile.contact.state;

import ebk.data.entities.models.store.Store;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final Store a;

    public b(Store store) {
        this.a = store;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && n.d(this.a, ((b) obj).a);
    }

    public final int hashCode() {
        Store store = this.a;
        if (store == null) {
            return 0;
        }
        return store.hashCode();
    }

    public final String toString() {
        return "PublicProfileContactModelState(store=" + this.a + ")";
    }
}
