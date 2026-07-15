package ebk.ui.pnp.pro_package.state;

import androidx.appcompat.app.s;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final List a;
    public final int b;

    public e(List list, int i) {
        this.a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.a.equals(eVar.a) || this.b != eVar.b) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((Boolean.FALSE.hashCode() + s.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "ProPackageViewState(packages=" + this.a + ", defaultSelectedPackage=" + this.b + ", isBookingButtonAvailable=" + Boolean.FALSE + ", selectedPairIndex=0)";
    }
}
