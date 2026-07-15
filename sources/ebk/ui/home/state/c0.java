package ebk.ui.home.state;

import androidx.camera.camera2.pipe.g1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends e0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final boolean i;
    public final int j;
    public final ArrayList k;
    public final a l;

    public c0(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, boolean z, int i, ArrayList arrayList, a aVar) {
        str.getClass();
        str2.getClass();
        str7.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = list;
        this.i = z;
        this.j = i;
        this.k = arrayList;
        this.l = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.jvm.internal.n.d(this.a, c0Var.a) && kotlin.jvm.internal.n.d(this.b, c0Var.b) && this.c.equals(c0Var.c) && this.d.equals(c0Var.d) && this.e.equals(c0Var.e) && this.f.equals(c0Var.f) && kotlin.jvm.internal.n.d(this.g, c0Var.g) && kotlin.jvm.internal.n.d(this.h, c0Var.h) && this.i == c0Var.i && this.j == c0Var.j && this.k.equals(c0Var.k) && kotlin.jvm.internal.n.d(this.l, c0Var.l);
    }

    public final int hashCode() {
        int iD = g1.d(this.k, androidx.appcompat.app.s.c(this.j, androidx.appcompat.app.s.e(androidx.appcompat.app.s.d(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31), 31);
        a aVar = this.l;
        return iD + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = g1.w("RegularAd(id=", this.a, ", title=", this.b, ", price=");
        androidx.compose.material.c.A(sbW, this.c, ", originalPrice=", this.d, ", priceContentDescription=");
        androidx.compose.material.c.A(sbW, this.e, ", imageUrl=", this.f, ", location=");
        androidx.room.coroutines.f.y(this.g, ", attributes=", ", isFavorite=", sbW, this.h);
        com.adyen.checkout.components.core.internal.data.model.i.B(sbW, this.i, ", likeCount=", this.j, ", imageBadges=");
        sbW.append(this.k);
        sbW.append(", detailsBadge=");
        sbW.append(this.l);
        sbW.append(")");
        return sbW.toString();
    }
}
