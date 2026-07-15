package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g9 {
    public static final f9 Companion = new f9();
    public final r1 a;

    public /* synthetic */ g9(int i, r1 r1Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = r1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g9) && kotlin.jvm.internal.n.d(this.a, ((g9) obj).a);
    }

    public final int hashCode() {
        r1 r1Var = this.a;
        if (r1Var == null) {
            return 0;
        }
        return Double.hashCode(r1Var.a);
    }

    public final String toString() {
        return "UserRating(averageRating=" + this.a + ")";
    }
}
