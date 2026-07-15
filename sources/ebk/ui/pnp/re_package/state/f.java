package ebk.ui.pnp.re_package.state;

import androidx.appcompat.app.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final List a;
    public final int b;

    public f(int i, ArrayList arrayList) {
        this.a = arrayList;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.b == fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + s.e(s.c(this.b, this.a.hashCode() * 31, 31), 31, false);
    }

    public final String toString() {
        return "REPackageViewState(pages=" + this.a + ", defaultSelectedPackage=" + this.b + ", isLoading=false, selectedPairIndex=0)";
    }
}
