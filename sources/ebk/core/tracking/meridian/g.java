package ebk.core.tracking.meridian;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements h {
    public final ebk.core.tracking.meridian.constants.b a;

    public g(ebk.core.tracking.meridian.constants.b bVar) {
        this.a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.a == ((g) obj).a;
    }

    @Override // ebk.core.tracking.meridian.h
    public final String getName() {
        ebk.core.tracking.meridian.constants.b bVar = this.a;
        if (bVar != null) {
            return bVar.toString();
        }
        return null;
    }

    @Override // ebk.core.tracking.meridian.h
    public final Object getValue() {
        return this.a;
    }

    public final int hashCode() {
        ebk.core.tracking.meridian.constants.b bVar = this.a;
        if (bVar == null) {
            return 0;
        }
        return bVar.hashCode();
    }

    public final String toString() {
        return "Static(value=" + this.a + ")";
    }
}
