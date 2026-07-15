package ebk.core.survey;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends ebk.ui.base.compose.e {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;

    public l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        com.adyen.checkout.components.core.internal.data.model.i.u(str, str2, str3, str4, str5);
        str6.getClass();
        str8.getClass();
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
        this.o = str14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.n.d(this.b, lVar.b) && kotlin.jvm.internal.n.d(this.c, lVar.c) && kotlin.jvm.internal.n.d(this.d, lVar.d) && kotlin.jvm.internal.n.d(this.e, lVar.e) && kotlin.jvm.internal.n.d(this.f, lVar.f) && kotlin.jvm.internal.n.d(this.g, lVar.g) && this.h.equals(lVar.h) && kotlin.jvm.internal.n.d(this.i, lVar.i) && this.j.equals(lVar.j) && this.k.equals(lVar.k) && this.l.equals(lVar.l) && this.m.equals(lVar.m) && this.n.equals(lVar.n) && this.o.equals(lVar.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(this.b.hashCode() * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("VipSellerTrustSurveyParameters(l1CategoryId=", this.b, ", l2CategoryId=", this.c, ", productPrice=");
        androidx.compose.material.c.A(sbW, this.d, ", creationDate=", this.e, ", sellerType=");
        androidx.compose.material.c.A(sbW, this.f, ", averageRating=", this.g, ", numberOfRatingsReceived=");
        androidx.compose.material.c.A(sbW, this.h, ", accountAge=", this.i, ", responseTime=");
        androidx.compose.material.c.A(sbW, this.j, ", kycVerified=", this.k, ", followers=");
        androidx.compose.material.c.A(sbW, this.l, ", satisfactionBadge=", this.m, ", satisfactionRating=");
        return androidx.compose.material.c.l(sbW, this.n, ", reliabilityBadge=", this.o, ")");
    }
}
