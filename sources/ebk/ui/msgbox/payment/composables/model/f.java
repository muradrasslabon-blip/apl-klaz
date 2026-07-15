package ebk.ui.msgbox.payment.composables.model;

import androidx.appcompat.app.s;
import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final String a;
    public final KdsIconography b;
    public final boolean c;

    public f(String str, KdsIconography kdsIconography, boolean z) {
        str.getClass();
        this.a = str;
        this.b = kdsIconography;
        this.c = z;
    }

    public static f a(f fVar, KdsIconography.DrawableRes drawableRes, int i) {
        String str = fVar.a;
        boolean z = (i & 4) != 0 ? fVar.c : false;
        fVar.getClass();
        str.getClass();
        return new f(str, drawableRes, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n.d(this.a, fVar.a) && n.d(this.b, fVar.b) && this.c == fVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        KdsIconography kdsIconography = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (kdsIconography == null ? 0 : kdsIconography.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentMessageViewTitleState(title=");
        sb.append(this.a);
        sb.append(", titleIcon=");
        sb.append(this.b);
        sb.append(", isHeadline=");
        return s.y(sb, this.c, ")");
    }
}
