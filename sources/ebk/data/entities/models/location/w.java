package ebk.data.entities.models.location;

import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w {
    public static final s Companion = new s();
    public final v a;

    public /* synthetic */ w(int i, v vVar) {
        if (1 == (i & 1)) {
            this.a = vVar;
        } else {
            z0.j(i, 1, r.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && kotlin.jvm.internal.n.d(this.a, ((w) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LocationsResponse(node=" + this.a + ")";
    }
}
