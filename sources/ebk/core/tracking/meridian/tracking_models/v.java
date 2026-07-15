package ebk.core.tracking.meridian.tracking_models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public final String a;
    public final double b;
    public final String c;

    public v(double d, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = d;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.n.d(this.a, vVar.a) && Double.compare(this.b, vVar.b) == 0 && kotlin.jvm.internal.n.d(this.c, vVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.material.c.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArticleTrackingData(title=");
        sb.append(this.a);
        sb.append(", netPriceAmount=");
        sb.append(this.b);
        return androidx.compose.material.c.k(sb, ", sku=", this.c, ")");
    }
}
