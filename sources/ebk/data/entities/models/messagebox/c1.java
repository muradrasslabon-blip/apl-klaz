package ebk.data.entities.models.messagebox;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c1 {
    public static final b1 Companion = new b1();
    public static final kotlin.h[] c = {null, kotlin.j.e(kotlin.k.PUBLICATION, new a(21))};
    public final double a;
    public final List b;

    public /* synthetic */ c1(int i, double d, List list) {
        if (3 != (i & 3)) {
            kotlinx.serialization.internal.z0.j(i, 3, a1.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return Double.compare(this.a, c1Var.a) == 0 && kotlin.jvm.internal.n.d(this.b, c1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RateUser(rate=" + this.a + ", reasons=" + this.b + ")";
    }

    public c1(double d, ArrayList arrayList) {
        this.a = d;
        this.b = arrayList;
    }
}
