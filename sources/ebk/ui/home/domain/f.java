package ebk.ui.home.domain;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements g {
    public final h a;

    public f(h hVar) {
        hVar.getClass();
        this.a = hVar;
    }

    @Override // ebk.ui.home.domain.g
    public final boolean a() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.a == ((f) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "VerticalFullWidth(ratio=" + this.a + ")";
    }
}
