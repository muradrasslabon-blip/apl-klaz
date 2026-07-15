package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l4<T> {
    public static final k4 Companion = new k4();
    public final Object a;
    public final Object b;

    static {
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.WrappedRange", null, 2);
        b1Var.k("min", true);
        b1Var.k("max", true);
    }

    public /* synthetic */ l4(int i, Object obj, Object obj2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = obj;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = obj2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return kotlin.jvm.internal.n.d(this.a, l4Var.a) && kotlin.jvm.internal.n.d(this.b, l4Var.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "WrappedRange(min=" + this.a + ", max=" + this.b + ")";
    }
}
