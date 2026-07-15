package ebk.ui.payment.pudo.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final kotlinx.collections.immutable.b h;
    public final boolean i;
    public final String j;
    public final boolean k;
    public final boolean l;
    public final boolean m;

    public h(String str, String str2, String str3, Integer num, String str4, String str5, String str6, kotlinx.collections.immutable.b bVar, boolean z, String str7, boolean z2, boolean z3, boolean z4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        bVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = bVar;
        this.i = z;
        this.j = str7;
        this.k = z2;
        this.l = z3;
        this.m = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.n.d(this.a, hVar.a) && kotlin.jvm.internal.n.d(this.b, hVar.b) && kotlin.jvm.internal.n.d(this.c, hVar.c) && kotlin.jvm.internal.n.d(this.d, hVar.d) && this.e.equals(hVar.e) && this.f.equals(hVar.f) && this.g.equals(hVar.g) && kotlin.jvm.internal.n.d(this.h, hVar.h) && this.i == hVar.i && kotlin.jvm.internal.n.d(this.j, hVar.j) && this.k == hVar.k && this.l == hVar.l && this.m == hVar.m;
    }

    public final int hashCode() {
        int iC = g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iE = s.e(com.google.android.exoplayer2.metadata.icy.b.f(this.h, g1.c(g1.c(g1.c((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31), 31, this.i);
        String str = this.j;
        return Boolean.hashCode(this.m) + s.e(s.e((iE + (str != null ? str.hashCode() : 0)) * 31, 31, this.k), 31, this.l);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("PudoLocationRowUiModel(id=", this.a, ", name=", this.b, ", carrierLabel=");
        androidx.room.coroutines.f.B(sbW, this.c, ", carrierLogoRes=", this.d, ", address=");
        androidx.compose.material.c.A(sbW, this.e, ", distanceBadge=", this.f, ", locationTypeBadge=");
        sbW.append(this.g);
        sbW.append(", openingHours=");
        sbW.append(this.h);
        sbW.append(", isTemporarilyClosed=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", closureReason=", this.j, ", isExpanded=", sbW, this.i);
        com.adyen.checkout.components.core.internal.data.model.i.C(sbW, this.k, ", isSelected=", this.l, ", isEnabled=");
        return s.y(sbW, this.m, ")");
    }
}
