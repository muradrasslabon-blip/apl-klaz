package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c4 {
    public static final b4 Companion = new b4();
    public final z3 a;
    public final z3 b;

    public /* synthetic */ c4(int i, z3 z3Var, z3 z3Var2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = z3Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = z3Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) obj;
        return kotlin.jvm.internal.n.d(this.a, c4Var.a) && kotlin.jvm.internal.n.d(this.b, c4Var.b);
    }

    public final int hashCode() {
        z3 z3Var = this.a;
        int iHashCode = (z3Var == null ? 0 : z3Var.hashCode()) * 31;
        z3 z3Var2 = this.b;
        return iHashCode + (z3Var2 != null ? z3Var2.hashCode() : 0);
    }

    public final String toString() {
        return "VoucherPaymentAndShippingOptions(shipping=" + this.a + ", transaction=" + this.b + ")";
    }

    public c4() {
        this.a = null;
        this.b = null;
    }
}
