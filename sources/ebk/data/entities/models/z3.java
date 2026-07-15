package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z3 {
    public static final y3 Companion = new y3();
    public final int a;
    public final String b;

    public /* synthetic */ z3(int i, int i2, String str) {
        if (3 != (i & 3)) {
            kotlinx.serialization.internal.z0.j(i, 3, x3.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return this.a == z3Var.a && kotlin.jvm.internal.n.d(this.b, z3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "VoucherPaymentAndShippingOption(amountInEuroCent=" + this.a + ", type=" + this.b + ")";
    }
}
