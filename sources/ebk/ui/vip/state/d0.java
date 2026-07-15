package ebk.ui.vip.state;

import androidx.camera.camera2.pipe.g1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends f0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final List l;
    public final boolean m;
    public final String n;
    public final ebk.ui.common.compose.ad_item.a o;
    public final kotlinx.collections.immutable.b p;
    public final kotlinx.collections.immutable.b q;

    public d0(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, List list, boolean z5, String str8, ebk.ui.common.compose.ad_item.a aVar, kotlinx.collections.immutable.b bVar, kotlinx.collections.immutable.b bVar2) {
        list.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = list;
        this.m = z5;
        this.n = str8;
        this.o = aVar;
        this.p = bVar;
        this.q = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.a.equals(d0Var.a) && this.b.equals(d0Var.b) && this.c.equals(d0Var.c) && this.d.equals(d0Var.d) && this.e.equals(d0Var.e) && this.f.equals(d0Var.f) && this.g.equals(d0Var.g) && this.h == d0Var.h && this.i == d0Var.i && this.j == d0Var.j && this.k == d0Var.k && kotlin.jvm.internal.n.d(this.l, d0Var.l) && this.m == d0Var.m && this.n.equals(d0Var.n) && kotlin.jvm.internal.n.d(this.o, d0Var.o) && kotlin.jvm.internal.n.d(this.p, d0Var.p) && kotlin.jvm.internal.n.d(this.q, d0Var.q);
    }

    public final int hashCode() {
        int iC = g1.c(androidx.appcompat.app.s.e(androidx.appcompat.app.s.d(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n);
        ebk.ui.common.compose.ad_item.a aVar = this.o;
        return this.q.hashCode() + com.google.android.exoplayer2.metadata.icy.b.f(this.p, (iC + (aVar == null ? 0 : aVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("OrganicAd(id=", this.a, ", imageUrl=", this.b, ", title=");
        androidx.compose.material.c.A(sbW, this.c, ", address=", this.d, ", date=");
        androidx.compose.material.c.A(sbW, this.e, ", price=", this.f, ", startingPrice=");
        androidx.room.coroutines.f.z(this.g, ", useAccentContainerColor=", ", hasVirtualTours=", sbW, this.h);
        com.adyen.checkout.components.core.internal.data.model.i.C(sbW, this.i, ", hasVideos=", this.j, ", hasFloorPlan=");
        de.kleinanzeigen.imagepicker.editor.composables.i.z(sbW, this.k, ", attributes=", this.l, ", showWatchlistAsFilled=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", contentDescription=", this.n, ", bottomLabel=", sbW, this.m);
        sbW.append(this.o);
        sbW.append(", topLabels=");
        sbW.append(this.p);
        sbW.append(", tags=");
        sbW.append(this.q);
        sbW.append(")");
        return sbW.toString();
    }
}
