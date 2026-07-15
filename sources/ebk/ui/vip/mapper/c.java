package ebk.ui.vip.mapper;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final ebk.ui.vip.state.h a;
    public final ebk.ui.vip.state.g b;
    public final ebk.ui.vip.state.h c;
    public final ebk.ui.vip.state.g d;

    public c(ebk.ui.vip.state.h hVar, ebk.ui.vip.state.h hVar2, ebk.ui.vip.state.g gVar, int i) {
        ebk.ui.vip.state.g gVar2 = ebk.ui.vip.state.g.PRIMARY;
        gVar = (i & 8) != 0 ? ebk.ui.vip.state.g.SECONDARY : gVar;
        hVar.getClass();
        gVar2.getClass();
        hVar2.getClass();
        gVar.getClass();
        this.a = hVar;
        this.b = gVar2;
        this.c = hVar2;
        this.d = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VipBottomBarButtonConfiguration(primary=" + this.a + ", primaryButtonDesign=" + this.b + ", secondary=" + this.c + ", secondaryButtonDesign=" + this.d + ")";
    }
}
