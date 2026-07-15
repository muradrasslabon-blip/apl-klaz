package ebk.ui.payment.status2.mapper;

import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final KdsIconography.DrawableRes b;

    public a(String str) {
        this.a = str;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        KdsIconography.DrawableRes drawableRes = this.b;
        return iHashCode + (drawableRes == null ? 0 : Integer.hashCode(drawableRes.a));
    }

    public final String toString() {
        return "ActionButtonContent(text=" + this.a + ", icon=" + this.b + ")";
    }

    public a(String str, KdsIconography.DrawableRes drawableRes) {
        this.a = str;
        this.b = drawableRes;
    }
}
