package ebk.data.entities.models.messagebox;

import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.payment.PaymentAnalyticsData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final g0 e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final Ad m;
    public final PaymentAnalyticsData n;
    public final String o;
    public final String p;

    public w(String str, String str2, String str3, String str4, g0 g0Var, String str5, String str6, String str7, int i, String str8, String str9, String str10, Ad ad, PaymentAnalyticsData paymentAnalyticsData, String str11, String str12) {
        com.adyen.checkout.components.core.internal.data.model.i.u(str, str2, str3, str4, str5);
        com.adyen.checkout.components.core.internal.data.model.i.u(str6, str7, str8, str9, str10);
        str12.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = g0Var;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = i;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = ad;
        this.n = paymentAnalyticsData;
        this.o = str11;
        this.p = str12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.n.d(this.a, wVar.a) && kotlin.jvm.internal.n.d(this.b, wVar.b) && kotlin.jvm.internal.n.d(this.c, wVar.c) && kotlin.jvm.internal.n.d(this.d, wVar.d) && this.e == wVar.e && kotlin.jvm.internal.n.d(this.f, wVar.f) && kotlin.jvm.internal.n.d(this.g, wVar.g) && kotlin.jvm.internal.n.d(this.h, wVar.h) && this.i == wVar.i && kotlin.jvm.internal.n.d(this.j, wVar.j) && kotlin.jvm.internal.n.d(this.k, wVar.k) && kotlin.jvm.internal.n.d(this.l, wVar.l) && this.m.equals(wVar.m) && this.n.equals(wVar.n) && kotlin.jvm.internal.n.d(this.o, wVar.o) && kotlin.jvm.internal.n.d(this.p, wVar.p);
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        g0 g0Var = this.e;
        int iHashCode = (this.n.hashCode() + de.kleinanzeigen.imagepicker.editor.composables.i.b(this.m, androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.c(this.i, androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((iC + (g0Var == null ? 0 : g0Var.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h), 31), 31, this.j), 31, this.k), 31, this.l), 31)) * 31;
        String str = this.o;
        return this.p.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("ConversationPaymentData(conversationId=", this.a, ", buyerUserId=", this.b, ", sellerUserId=");
        androidx.compose.material.c.A(sbW, this.c, ", buyerName=", this.d, ", role=");
        sbW.append(this.e);
        sbW.append(", adId=");
        sbW.append(this.f);
        sbW.append(", adTitle=");
        androidx.compose.material.c.A(sbW, this.g, ", adImage=", this.h, ", adPriceInEuroCent=");
        com.adyen.checkout.components.core.internal.data.model.i.w(sbW, this.i, ", adCategoryId=", this.j, ", adL1CategoryId=");
        androidx.compose.material.c.A(sbW, this.k, ", adL2CategoryId=", this.l, ", ad=");
        sbW.append(this.m);
        sbW.append(", paymentAnalyticsData=");
        sbW.append(this.n);
        sbW.append(", counterOfferId=");
        return androidx.compose.material.c.l(sbW, this.o, ", conversationPartnerName=", this.p, ")");
    }
}
