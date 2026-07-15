package ebk.ui.vip.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends o0 {
    public final de.kleinanzeigen.liberty.f a;

    public l0(de.kleinanzeigen.liberty.f fVar) {
        fVar.getClass();
        this.a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && kotlin.jvm.internal.n.d(this.a, ((l0) obj).a);
    }

    public final int hashCode() {
        return this.a.i.hashCode();
    }

    public final String toString() {
        return "SponsoredAd(adSlot=" + this.a + ")";
    }
}
