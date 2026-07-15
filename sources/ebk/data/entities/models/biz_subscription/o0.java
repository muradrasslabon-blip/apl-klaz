package ebk.data.entities.models.biz_subscription;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o0 {
    public static final n0 Companion = new n0();
    public final String a;
    public final ebk.data.entities.models.ad.pro_quota.y b;

    public /* synthetic */ o0(int i, String str, ebk.data.entities.models.ad.pro_quota.y yVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = yVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.n.d(this.a, o0Var.a) && kotlin.jvm.internal.n.d(this.b, o0Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ebk.data.entities.models.ad.pro_quota.y yVar = this.b;
        return iHashCode + (yVar != null ? yVar.hashCode() : 0);
    }

    public final String toString() {
        return "PostAdValidation(event=" + this.a + ", display=" + this.b + ")";
    }
}
