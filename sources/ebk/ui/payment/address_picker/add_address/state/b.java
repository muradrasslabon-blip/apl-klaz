package ebk.ui.payment.address_picker.add_address.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final a b;
    public final a c;
    public final a d;
    public final a e;
    public final a f;
    public final a g;
    public final a h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public b(String str, a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.e = aVar4;
        this.f = aVar5;
        this.g = aVar6;
        this.h = aVar7;
        this.i = z;
        this.j = z2;
        this.k = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.b.equals(bVar.b) && this.c.equals(bVar.c) && this.d.equals(bVar.d) && this.e.equals(bVar.e) && this.f.equals(bVar.f) && this.g.equals(bVar.g) && this.h.equals(bVar.h) && this.i == bVar.i && this.j == bVar.j && this.k == bVar.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + s.e(s.e((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentAddAddressViewState(toolbarTitle=");
        sb.append(this.a);
        sb.append(", firstName=");
        sb.append(this.b);
        sb.append(", lastName=");
        sb.append(this.c);
        sb.append(", street=");
        sb.append(this.d);
        sb.append(", houseNumber=");
        sb.append(this.e);
        sb.append(", city=");
        sb.append(this.f);
        sb.append(", zipCode=");
        sb.append(this.g);
        sb.append(", additional=");
        sb.append(this.h);
        sb.append(", isLoading=");
        i.C(sb, this.i, ", isInputEnabled=", this.j, ", hasValidationErrors=");
        return s.y(sb, this.k, ")");
    }
}
