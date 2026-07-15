package ebk.ui.user_profile.ads.adapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends i {
    public final de.kleinanzeigen.liberty.f c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(de.kleinanzeigen.liberty.f fVar) {
        super(5, p.SINGLE);
        fVar.getClass();
        this.c = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.n.d(this.c, ((f) obj).c);
    }

    public final int hashCode() {
        return this.c.i.hashCode();
    }

    public final String toString() {
        return "SponsoredAdItem(adSlot=" + this.c + ")";
    }
}
