package ebk.ui.ad_comparison.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final String i;

    public h(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, String str5, String str6) {
        str.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = z2;
        this.g = z3;
        this.h = str5;
        this.i = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return n.d(this.a, hVar.a) && this.b.equals(hVar.b) && n.d(this.c, hVar.c) && this.d.equals(hVar.d) && this.e == hVar.e && this.f == hVar.f && this.g == hVar.g && this.h.equals(hVar.h) && this.i.equals(hVar.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + g1.c(s.e(s.e(s.e(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("AdComparisonPriceViewState(adId=", this.a, ", label=", this.b, ", price=");
        androidx.compose.material.c.A(sbW, this.c, ", contentDescription=", this.d, ", isHighlighted=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbW, this.e, ", showFinancingSlot=", this.f, ", showFinancingButton=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", financingButtonText=", this.h, ", financingButtonContentDescription=", sbW, this.g);
        return b0.d(this.i, ")", sbW);
    }
}
