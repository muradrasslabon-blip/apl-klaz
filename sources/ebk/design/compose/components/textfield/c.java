package ebk.design.compose.components.textfield;

import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends KdsTextFieldTrailingIcon {
    public final KdsIconography.DrawableRes a;
    public final Integer b;
    public final Function0 c;

    public c(KdsIconography.DrawableRes drawableRes, Integer num, Function0 function0) {
        this.a = drawableRes;
        this.b = num;
        this.c = function0;
    }

    @Override // ebk.design.compose.components.textfield.KdsTextFieldTrailingIcon
    public final Function0 a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && kotlin.jvm.internal.n.d(this.b, cVar.b) && kotlin.jvm.internal.n.d(this.c, cVar.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Function0 function0 = this.c;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "KdsIcon(icon=" + this.a + ", contentDescription=" + this.b + ", onClick=" + this.c + ")";
    }
}
