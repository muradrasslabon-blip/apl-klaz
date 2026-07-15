package ebk.data.entities.models.status;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material.c;
import androidx.room.coroutines.f;
import de.kleinanzeigen.imagepicker.editor.composables.i;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.payment.AdInfo;
import ebk.data.entities.models.payment.PaymentAnalyticsData;
import ebk.data.entities.models.payment.PaymentStateDetails;
import ebk.data.entities.models.payment.o7;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final AdInfo a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final PaymentStateDetails g;
    public final boolean h;
    public final PaymentAnalyticsData i;
    public final Ad j;
    public final o7 k;

    public a(AdInfo adInfo, String str, String str2, String str3, String str4, List list, PaymentStateDetails paymentStateDetails, boolean z, PaymentAnalyticsData paymentAnalyticsData, Ad ad, o7 o7Var) {
        adInfo.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        paymentAnalyticsData.getClass();
        ad.getClass();
        o7Var.getClass();
        this.a = adInfo;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = paymentStateDetails;
        this.h = z;
        this.i = paymentAnalyticsData;
        this.j = ad;
        this.k = o7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && n.d(this.c, aVar.c) && n.d(this.d, aVar.d) && n.d(this.e, aVar.e) && n.d(this.f, aVar.f) && n.d(this.g, aVar.g) && this.h == aVar.h && n.d(this.i, aVar.i) && n.d(this.j, aVar.j) && this.k == aVar.k;
    }

    public final int hashCode() {
        int iD = s.d(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        PaymentStateDetails paymentStateDetails = this.g;
        return this.k.hashCode() + i.b(this.j, (this.i.hashCode() + s.e((iD + (paymentStateDetails == null ? 0 : paymentStateDetails.hashCode())) * 31, 31, this.h)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatusSectionModel(adInfo=");
        sb.append(this.a);
        sb.append(", buyerId=");
        sb.append(this.b);
        sb.append(", sellerId=");
        c.A(sb, this.c, ", conversationId=", this.d, ", negotiationId=");
        f.y(this.e, ", actions=", ", paymentStateDetails=", sb, this.f);
        sb.append(this.g);
        sb.append(", isSeller=");
        sb.append(this.h);
        sb.append(", paymentAnalyticsData=");
        sb.append(this.i);
        sb.append(", ad=");
        sb.append(this.j);
        sb.append(", shippingPaymentFlow=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
