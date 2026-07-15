package ebk.ui.home.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends m {
    public final de.kleinanzeigen.liberty.f a;
    public final int b;
    public final int c;

    public k(de.kleinanzeigen.liberty.f fVar, int i, int i2) {
        this.a = fVar;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a.equals(kVar.a) && this.b == kVar.b && this.c == kVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + androidx.appcompat.app.s.c(this.b, this.a.i.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SponsoredAd(adSlot=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", mappedPosition=");
        return androidx.appcompat.app.s.n(this.c, ")", sb);
    }
}
