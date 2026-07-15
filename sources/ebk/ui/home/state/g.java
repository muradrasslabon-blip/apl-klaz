package ebk.ui.home.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final de.kleinanzeigen.liberty.f a;
    public final boolean b;
    public final boolean c;

    public g(de.kleinanzeigen.liberty.f fVar, boolean z, boolean z2) {
        this.a = fVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a) && this.b == gVar.b && this.c == gVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.appcompat.app.s.e(this.a.i.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeedAdSlot(adSlot=");
        sb.append(this.a);
        sb.append(", isFullWidth=");
        sb.append(this.b);
        sb.append(", isCategoryTakeover=");
        return androidx.appcompat.app.s.y(sb, this.c, ")");
    }
}
