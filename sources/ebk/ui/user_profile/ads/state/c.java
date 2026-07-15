package ebk.ui.user_profile.ads.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {
    public final de.kleinanzeigen.liberty.f a;

    public c(de.kleinanzeigen.liberty.f fVar) {
        this.a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a.equals(((c) obj).a);
    }

    public final int hashCode() {
        return this.a.i.hashCode();
    }

    public final String toString() {
        return "SponsoredAdItem(adSlot=" + this.a + ")";
    }
}
