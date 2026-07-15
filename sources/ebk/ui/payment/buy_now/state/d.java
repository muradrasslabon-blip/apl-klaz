package ebk.ui.payment.buy_now.state;

import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public d(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && n.d(this.b, dVar.b) && this.c.equals(dVar.c) && this.d.equals(dVar.d) && this.e.equals(dVar.e) && this.f.equals(dVar.f) && this.g.equals(dVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + g1.c(g1.c(g1.c(g1.c(g1.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbN = i.n("BuyNowSellerConfirmationSubViewState(isLoading=", this.a, ", adTitle=", this.b, ", adImageUrl=");
        androidx.compose.material.c.A(sbN, this.c, ", titleText=", this.d, ", shippingPriceInfoText=");
        androidx.compose.material.c.A(sbN, this.e, ", description1Text=", this.f, ", description2Text=");
        return b0.d(this.g, ")", sbN);
    }
}
