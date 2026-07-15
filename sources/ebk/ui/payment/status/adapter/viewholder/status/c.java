package ebk.ui.payment.status.adapter.viewholder.status;

import androidx.appcompat.app.s;
import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final String a;
    public final KdsIconography.DrawableRes b;

    public c(String str, KdsIconography.DrawableRes drawableRes) {
        str.getClass();
        this.a = str;
        this.b = drawableRes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a.equals(cVar.a) && n.d(this.b, cVar.b);
    }

    public final int hashCode() {
        int iC = s.c(-1, this.a.hashCode() * 31, 31);
        KdsIconography.DrawableRes drawableRes = this.b;
        return iC + (drawableRes == null ? 0 : Integer.hashCode(drawableRes.a));
    }

    public final String toString() {
        return "StatusActionButtonProperty2(text=" + this.a + ", textResId=-1, paymentIcon=" + this.b + ")";
    }
}
