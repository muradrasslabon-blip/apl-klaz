package ebk.ui.payment.status2.state;

import ebk.ui.payment.status2.sections.progress.e;
import ebk.ui.payment.status2.sections.status.g;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean a;
    public final g b;
    public final e c;
    public final List d;

    public a(boolean z, g gVar, e eVar, List list) {
        list.getClass();
        this.a = z;
        this.b = gVar;
        this.c = eVar;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && n.d(this.b, aVar.b) && n.d(this.c, aVar.c) && n.d(this.d, aVar.d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        g gVar = this.b;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        e eVar = this.c;
        return this.d.hashCode() + ((iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "StatusDisplayViewState(isLoading=" + this.a + ", paymentStatus=" + this.b + ", paymentProgressStatus=" + this.c + ", paymentInfos=" + this.d + ")";
    }
}
