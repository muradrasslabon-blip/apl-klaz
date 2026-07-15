package ebk.ui.home.vm;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final Map a;
    public final de.kleinanzeigen.liberty.f b;

    public g(Map map, de.kleinanzeigen.liberty.f fVar) {
        map.getClass();
        this.a = map;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.n.d(this.a, gVar.a) && kotlin.jvm.internal.n.d(this.b, gVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        de.kleinanzeigen.liberty.f fVar = this.b;
        return iHashCode + (fVar == null ? 0 : fVar.i.hashCode());
    }

    public final String toString() {
        return "TabAdvertisingResult(regularSlots=" + this.a + ", categoryTakeoverSlot=" + this.b + ")";
    }
}
