package ebk.ui.home.compose.multiplestartpages;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {
    public final ebk.ui.ad_comparison.compose.j c;

    public b(ebk.ui.ad_comparison.compose.j jVar) {
        super(6);
        this.c = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.c.equals(((b) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "With6Ads(imageConfig=" + this.c + ")";
    }
}
