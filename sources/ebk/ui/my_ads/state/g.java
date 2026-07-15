package ebk.ui.my_ads.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends s {
    public final ebk.ui.common.compose.i b;
    public final boolean c;
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ebk.ui.common.compose.i iVar, boolean z, boolean z2) {
        super(true);
        iVar.getClass();
        this.b = iVar;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.b == gVar.b && this.c == gVar.c && this.d == gVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + androidx.appcompat.app.s.e(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty(type=");
        sb.append(this.b);
        sb.append(", hasButtonListener=");
        sb.append(this.c);
        sb.append(", hasImageListener=");
        return androidx.appcompat.app.s.y(sb, this.d, ")");
    }
}
