package com.skydoves.balloon.vectortext;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public Integer a;
    public Integer b;
    public Integer c;
    public Integer d;
    public CharSequence e;
    public Integer f;
    public Integer g;
    public Integer h;
    public Integer i;
    public Integer j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && n.d(this.c, aVar.c) && n.d(this.d, aVar.d) && this.e.equals(aVar.e) && n.d(this.f, aVar.f) && n.d(this.g, aVar.g) && n.d(this.h, aVar.h) && n.d(this.i, aVar.i) && n.d(this.j, aVar.j);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.d;
        int iHashCode4 = (this.e.hashCode() + s.e((iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 28629151, 31, false)) * 923521;
        Integer num5 = this.f;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.g;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.h;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.i;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.j;
        return iHashCode8 + (num9 != null ? num9.hashCode() : 0);
    }

    public final String toString() {
        Integer num = this.a;
        Integer num2 = this.b;
        Integer num3 = this.c;
        Integer num4 = this.d;
        CharSequence charSequence = this.e;
        Integer num5 = this.f;
        Integer num6 = this.g;
        Integer num7 = this.h;
        Integer num8 = this.i;
        Integer num9 = this.j;
        StringBuilder sb = new StringBuilder("VectorTextViewParams(drawableStartRes=");
        sb.append(num);
        sb.append(", drawableEndRes=");
        sb.append(num2);
        sb.append(", drawableBottomRes=");
        i.z(sb, num3, ", drawableTopRes=", num4, ", drawableStart=null, drawableEnd=null, drawableBottom=null, drawableTop=null, isRtlLayout=false, contentDescription=");
        sb.append((Object) charSequence);
        sb.append(", compoundDrawablePadding=null, iconWidth=null, iconHeight=null, compoundDrawablePaddingRes=");
        sb.append(num5);
        sb.append(", tintColor=");
        i.z(sb, num6, ", widthRes=", num7, ", heightRes=");
        sb.append(num8);
        sb.append(", squareSizeRes=");
        sb.append(num9);
        sb.append(")");
        return sb.toString();
    }
}
