package ebk.ui.post_ad.state.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w {
    public final boolean a;
    public final boolean b;

    public w(int i, boolean z, boolean z2) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.a == wVar.a && this.b == wVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + androidx.appcompat.app.s.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "PostAdDraftsViewState(isDraftButtonVisible=" + this.a + ", isDraftButtonEnabled=" + this.b + ", showTooltip=true)";
    }
}
