package ebk.data.entities.models.bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n0 {
    public static final m0 Companion = new m0();
    public final o a;
    public final String b;

    public /* synthetic */ n0(int i, o oVar, String str) {
        this.a = (i & 1) == 0 ? new o() : oVar;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return kotlin.jvm.internal.n.d(this.a, n0Var.a) && kotlin.jvm.internal.n.d(this.b, n0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BundlePrice(amount=" + this.a + ", periodicityDescription=" + this.b + ")";
    }

    public n0() {
        this.a = new o();
        this.b = "";
    }
}
