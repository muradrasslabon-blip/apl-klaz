package ebk.ui.post_ad.state.model;

import ebk.ui.post_ad.entities.CategoryPath;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements g {
    public final b a;

    static {
        ebk.ui.post_ad.entities.b bVar = CategoryPath.Companion;
    }

    public f(b bVar) {
        this.a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.a.equals(((f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(postAdAiChanges=" + this.a + ")";
    }
}
