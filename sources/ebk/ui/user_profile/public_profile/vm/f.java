package ebk.ui.user_profile.public_profile.vm;

import ebk.data.entities.models.store.Store;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends g {
    public final Store a;

    public f(Store store) {
        store.getClass();
        this.a = store;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.n.d(this.a, ((f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowShareDialog(store=" + this.a + ")";
    }
}
