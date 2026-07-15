package ebk.ui.my_ads.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends s {
    public final ebk.ui.my_ads.h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ebk.ui.my_ads.h hVar) {
        super(true);
        hVar.getClass();
        this.b = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.n.d(this.b, ((h) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Header(myAdsUserProfileHeaderViewState=" + this.b + ")";
    }
}
