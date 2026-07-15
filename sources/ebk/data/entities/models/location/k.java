package ebk.data.entities.models.location;

import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k {
    public static final g Companion = new g();
    public final j a;

    public /* synthetic */ k(int i, j jVar) {
        if (1 == (i & 1)) {
            this.a = jVar;
        } else {
            z0.j(i, 1, f.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && kotlin.jvm.internal.n.d(this.a, ((k) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "LocationResponse(node=" + this.a + ")";
    }
}
