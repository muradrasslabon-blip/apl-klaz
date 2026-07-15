package ebk.ui.business_hub.ui;

import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public final String a;
    public final KdsIconography b;
    public final Function0 c;

    public k(KdsIconography.DrawableRes drawableRes, String str, Function0 function0) {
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
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return n.d(this.a, kVar.a) && n.d(this.b, kVar.b) && n.d(this.c, kVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        KdsIconography kdsIconography = this.b;
        return this.c.hashCode() + ((iHashCode + (kdsIconography == null ? 0 : kdsIconography.hashCode())) * 31);
    }

    public final String toString() {
        return "PickerSubItem(label=" + this.a + ", endIcon=" + this.b + ", onClick=" + this.c + ")";
    }
}
