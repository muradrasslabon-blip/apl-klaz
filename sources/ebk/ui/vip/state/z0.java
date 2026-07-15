package ebk.ui.vip.state;

import ebk.design.compose.components.icons.KdsIconography;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 {
    public final String a;
    public final KdsIconography.DrawableRes b;

    public z0(String str, KdsIconography.DrawableRes drawableRes) {
        this.a = str;
        this.b = drawableRes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.a.equals(z0Var.a) && this.b.equals(z0Var.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "VipUserBadgeViewState(title=" + this.a + ", icon=" + this.b + ")";
    }
}
