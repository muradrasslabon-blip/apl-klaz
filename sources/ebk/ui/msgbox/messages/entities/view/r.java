package ebk.ui.msgbox.messages.entities.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public final String a;

    public r(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && kotlin.jvm.internal.n.d(this.a, ((r) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + androidx.appcompat.app.s.e(this.a.hashCode() * 31, 31, false);
    }

    public final String toString() {
        return androidx.appcompat.app.s.s("RatingBannerViewState(userName=", this.a, ", isTransaction=false, showSubtitle=false)");
    }
}
