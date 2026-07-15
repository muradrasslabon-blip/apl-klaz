package ebk.ui.post_ad.ad_capping_dialog.state;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public b(String str, int i, int i2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + s.c(this.c, s.c(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.material.c.n("AdCappingDialogProgressViewState(title=", this.a, ", progress=", ", background=", this.b);
        sbN.append(this.c);
        sbN.append(", isVisible=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
