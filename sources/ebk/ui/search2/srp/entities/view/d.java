package ebk.ui.search2.srp.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public final kotlinx.collections.immutable.b a;
    public final kotlinx.collections.immutable.b b;

    public d(kotlinx.collections.immutable.b bVar, kotlinx.collections.immutable.b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        this.a = bVar;
        this.b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.a, dVar.a) && kotlin.jvm.internal.n.d(this.b, dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SRPAdAttributesViewState(topTags=" + this.a + ", bottomTags=" + this.b + ")";
    }
}
