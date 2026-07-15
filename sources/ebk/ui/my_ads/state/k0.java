package ebk.ui.my_ads.state;

import ebk.data.entities.models.store.Store;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 extends c1 {
    public final Store a;

    public k0(Store store) {
        store.getClass();
        this.a = store;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k0) && kotlin.jvm.internal.n.d(this.a, ((k0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShareStoreProfile(store=" + this.a + ")";
    }
}
