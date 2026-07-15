package ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.adapter.model;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material.c;
import com.google.android.exoplayer2.metadata.icy.b;
import ebk.data.entities.models.payment.n2;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final n2 a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;

    public a(n2 n2Var, String str, int i, int i2, boolean z, boolean z2) {
        n2Var.getClass();
        str.getClass();
        this.a = n2Var;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && n.d(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + s.e(s.c(this.d, s.c(this.c, g1.c(this.a.hashCode() * 31, 31, this.b), 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentMethodSelectorItem(paymentMethod=");
        sb.append(this.a);
        sb.append(", displayName=");
        sb.append(this.b);
        sb.append(", subText=");
        c.v(sb, this.c, ", icon=", this.d, ", isNew=");
        return b.p(sb, this.e, ", isChecked=", this.f, ")");
    }
}
