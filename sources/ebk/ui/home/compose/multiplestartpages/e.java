package ebk.ui.home.compose.multiplestartpages;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends f {
    public final ebk.ui.ad_comparison.compose.j b;

    public e(ebk.ui.ad_comparison.compose.j jVar) {
        super(4);
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.b.equals(((e) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "With4Ads(imageConfig=" + this.b + ")";
    }
}
