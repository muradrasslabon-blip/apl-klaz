package ebk.ui.ad_comparison.state;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public final String a;
    public final boolean b;
    public final boolean c;

    public k(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a.equals(kVar.a) && this.b == kVar.b && this.c == kVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return s.y(com.adyen.checkout.components.core.internal.data.model.i.l("AdComparisonToolbarViewState(title=", this.a, ", showBack=", this.b, ", showInfo="), this.c, ")");
    }
}
