package ebk.ui.my_ads.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public final boolean a;
    public final String b;
    public final int c;
    public final boolean d;

    public v(String str, int i, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.a == vVar.a && this.b.equals(vVar.b) && this.c == vVar.c && this.d == vVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + androidx.appcompat.app.s.c(this.c, androidx.camera.camera2.pipe.g1.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbN = com.adyen.checkout.components.core.internal.data.model.i.n("MyAdsSearchSortViewState(isClearSearchButtonVisible=", this.a, ", currentQuery=", this.b, ", cursorPosition=");
        sbN.append(this.c);
        sbN.append(", hasFocus=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
