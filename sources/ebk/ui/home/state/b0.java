package ebk.ui.home.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends e0 {
    public final de.kleinanzeigen.liberty.f a;
    public final int b;
    public final int c;
    public final e d;

    public b0(de.kleinanzeigen.liberty.f fVar, int i, int i2, e eVar) {
        eVar.getClass();
        this.a = fVar;
        this.b = i;
        this.c = i2;
        this.d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.a.equals(b0Var.a) && this.b == b0Var.b && this.c == b0Var.c && this.d == b0Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.appcompat.app.s.c(this.c, androidx.appcompat.app.s.c(this.b, this.a.i.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "AdvertisingAd(adSlot=" + this.a + ", position=" + this.b + ", mappedPosition=" + this.c + ", layoutType=" + this.d + ")";
    }
}
