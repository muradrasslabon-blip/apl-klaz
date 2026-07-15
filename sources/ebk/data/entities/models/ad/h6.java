package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h6 {
    public static final a6 Companion = new a6();
    public final d6 a;
    public final String b;
    public final g6 c;

    public /* synthetic */ h6(int i, d6 d6Var, String str, g6 g6Var) {
        if (1 != (i & 1)) {
            kotlinx.serialization.internal.z0.j(i, 1, z5.a.getDescriptor());
            throw null;
        }
        this.a = d6Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = g6Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6)) {
            return false;
        }
        h6 h6Var = (h6) obj;
        return kotlin.jvm.internal.n.d(this.a, h6Var.a) && kotlin.jvm.internal.n.d(this.b, h6Var.b) && kotlin.jvm.internal.n.d(this.c, h6Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        g6 g6Var = this.c;
        return iHashCode2 + (g6Var != null ? g6Var.hashCode() : 0);
    }

    public final String toString() {
        return "PagedListAdsResponse(node=" + this.a + ", correlationId=" + this.b + ", searchOptions=" + this.c + ")";
    }
}
