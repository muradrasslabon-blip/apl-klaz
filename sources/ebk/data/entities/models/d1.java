package ebk.data.entities.models;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g(with = ebk.data.entities.serializers.f.class)
public final class d1 {
    public static final c1 Companion = new c1();
    public final List a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final List h;
    public final List i;
    public final ebk.data.entities.models.feed.c j;
    public final List k;

    public d1(List list, int i, String str, String str2, int i2, String str3, String str4, List list2, List list3, ebk.data.entities.models.feed.c cVar, List list4) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = i2;
        this.f = str3;
        this.g = str4;
        this.h = list2;
        this.i = list3;
        this.j = cVar;
        this.k = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return kotlin.jvm.internal.n.d(this.a, d1Var.a) && this.b == d1Var.b && this.c.equals(d1Var.c) && this.d.equals(d1Var.d) && this.e == d1Var.e && this.f.equals(d1Var.f) && this.g.equals(d1Var.g) && kotlin.jvm.internal.n.d(this.h, d1Var.h) && kotlin.jvm.internal.n.d(this.i, d1Var.i) && kotlin.jvm.internal.n.d(this.j, d1Var.j) && kotlin.jvm.internal.n.d(this.k, d1Var.k);
    }

    public final int hashCode() {
        int iD = androidx.appcompat.app.s.d(androidx.appcompat.app.s.d(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.c(this.e, androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.c(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        ebk.data.entities.models.feed.c cVar = this.j;
        return this.k.hashCode() + ((iD + (cVar == null ? 0 : cVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Feed(items=");
        sb.append(this.a);
        sb.append(", itemsPerPage=");
        sb.append(this.b);
        sb.append(", nextLink=");
        androidx.compose.material.c.A(sb, this.c, ", selfLink=", this.d, ", pageIndex=");
        com.adyen.checkout.components.core.internal.data.model.i.w(sb, this.e, ", topCategoryLevelOne=", this.f, ", topCategoryLevelTwo=");
        androidx.room.coroutines.f.y(this.g, ", recentKeywordsList=", ", recentCategoriesList=", sb, this.h);
        sb.append(this.i);
        sb.append(", promotedSeller=");
        sb.append(this.j);
        sb.append(", lastViewedItems=");
        return androidx.appcompat.app.s.w(sb, this.k, ")");
    }
}
