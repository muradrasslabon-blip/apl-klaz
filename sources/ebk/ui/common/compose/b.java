package ebk.ui.common.compose;

import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final KdsIconography b;
    public final Function0 c;

    public b(KdsIconography.DrawableRes drawableRes, String str, Function0 function0) {
        str.getClass();
        function0.getClass();
        this.a = str;
        this.b = drawableRes;
        this.c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.n.d(this.a, bVar.a) && kotlin.jvm.internal.n.d(this.b, bVar.b) && kotlin.jvm.internal.n.d(this.c, bVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        KdsIconography kdsIconography = this.b;
        return this.c.hashCode() + ((iHashCode + (kdsIconography == null ? 0 : kdsIconography.hashCode())) * 31);
    }

    public final String toString() {
        return "CTA(text=" + this.a + ", icon=" + this.b + ", onClick=" + this.c + ")";
    }
}
