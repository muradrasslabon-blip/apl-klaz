package ebk.ui.payment.offer.state;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public k(String str, boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.a && this.b == kVar.b && this.c == kVar.c && this.d.equals(kVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("SendButtonState(isEnabled=", ", isLoading=", ", isVisible=", this.a, this.b);
        sbM.append(this.c);
        sbM.append(", text=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }
}
