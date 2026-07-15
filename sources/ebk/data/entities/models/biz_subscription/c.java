package ebk.data.entities.models.biz_subscription;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {
    public static final b Companion = new b();
    public final Long a;
    public final Long b;
    public final Double c;

    public /* synthetic */ c(int i, Long l, Long l2, Double d) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && kotlin.jvm.internal.n.d(this.b, cVar.b) && kotlin.jvm.internal.n.d(this.c, cVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d = this.c;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "AdQuotaPrice(id=" + this.a + ", maxActive=" + this.b + ", price=" + this.c + ")";
    }
}
