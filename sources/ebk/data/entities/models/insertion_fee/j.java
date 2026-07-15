package ebk.data.entities.models.insertion_fee;

import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j {
    public static final i Companion = new i();
    public final String a;
    public final double b;

    public /* synthetic */ j(int i, String str, double d) {
        if (3 != (i & 3)) {
            z0.j(i, 3, h.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return n.d(this.a, jVar.a) && Double.compare(this.b, jVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsertionFeeRequest(categoryId=" + this.a + ", adPrice=" + this.b + ")";
    }

    public j(double d, String str) {
        str.getClass();
        this.a = str;
        this.b = d;
    }
}
