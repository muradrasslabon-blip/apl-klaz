package ebk.design.compose.components.rating;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final float a;
    public final float b;

    public h(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return androidx.compose.ui.unit.f.b(this.a, hVar.a) && androidx.compose.ui.unit.f.b(this.b, hVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("KdsRatingMetrics(iconSize=", androidx.compose.ui.unit.f.c(this.a), ", spacing=", androidx.compose.ui.unit.f.c(this.b), ")");
    }
}
