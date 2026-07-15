package ebk.util.platform.device_location;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final double a;
    public final double b;
    public final long c;

    public a(double d, double d2, long j) {
        this.a = d;
        this.b = d2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.a, aVar.a) == 0 && Double.compare(this.b, aVar.b) == 0 && this.c == aVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + androidx.compose.material.c.b(Double.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "GpsLocation(latitude=" + this.a + ", longitude=" + this.b + ", time=" + this.c + ")";
    }
}
