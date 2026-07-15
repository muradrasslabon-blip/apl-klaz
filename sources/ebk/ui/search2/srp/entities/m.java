package ebk.ui.search2.srp.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public final n a;
    public final ebk.k b;

    public m(n nVar, ebk.k kVar) {
        nVar.getClass();
        kVar.getClass();
        this.a = nVar;
        this.b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && this.b == mVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SRPLayoutConfig(layoutType=" + this.a + ", windowWidth=" + this.b + ")";
    }
}
