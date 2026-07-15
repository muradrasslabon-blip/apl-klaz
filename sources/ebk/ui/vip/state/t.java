package ebk.ui.vip.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.adyen.checkout.components.core.internal.util.a {
    public final double a;
    public final double b;
    public final double c;

    public t(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Double.compare(this.a, tVar.a) == 0 && Double.compare(this.b, tVar.b) == 0 && Double.compare(this.c, tVar.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + androidx.compose.material.c.b(Double.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "RadiusMarker(latitude=" + this.a + ", longitude=" + this.b + ", radius=" + this.c + ")";
    }
}
