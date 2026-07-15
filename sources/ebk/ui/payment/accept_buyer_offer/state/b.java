package ebk.ui.payment.accept_buyer_offer.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.payment.g6;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final g6 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final boolean g;

    public b(g6 g6Var, String str, String str2, String str3, String str4, int i, boolean z) {
        g6Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = g6Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && n.d(this.b, bVar.b) && n.d(this.c, bVar.c) && n.d(this.d, bVar.d) && n.d(this.e, bVar.e) && this.f == bVar.f && this.g == bVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + s.c(this.f, g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AcceptBuyerOfferBottomSheetShippingViewState(shippingType=");
        sb.append(this.a);
        sb.append(", carrierId=");
        sb.append(this.b);
        sb.append(", carrierName=");
        androidx.compose.material.c.A(sb, this.c, ", shippingOptionName=", this.d, ", shippingOptionDescription=");
        androidx.compose.material.c.w(sb, this.f, this.e, ", liabilityLimitInEuroCent=", ", shouldShowShippingDetails=");
        return s.y(sb, this.g, ")");
    }
}
