package ebk.ui.common.compose;

import ebk.design.compose.components.icons.KdsIconography;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r1 {
    public final String a;
    public final KdsIconography.DrawableRes b;
    public final String c;
    public final String d;

    public r1(KdsIconography.DrawableRes drawableRes, String str, String str2, String str3) {
        str.getClass();
        this.a = str;
        this.b = drawableRes;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return kotlin.jvm.internal.n.d(this.a, r1Var.a) && kotlin.jvm.internal.n.d(this.b, r1Var.b) && kotlin.jvm.internal.n.d(this.c, r1Var.c) && kotlin.jvm.internal.n.d(this.d, r1Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        KdsIconography.DrawableRes drawableRes = this.b;
        int iHashCode2 = (iHashCode + (drawableRes == null ? 0 : Integer.hashCode(drawableRes.a))) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RowItem(text=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", endText=");
        return androidx.compose.material.c.l(sb, this.c, ", oldEndText=", this.d, ")");
    }

    public /* synthetic */ r1(String str, KdsIconography.DrawableRes drawableRes, String str2, int i) {
        this((i & 2) != 0 ? null : drawableRes, str, (i & 4) != 0 ? null : str2, (String) null);
    }
}
