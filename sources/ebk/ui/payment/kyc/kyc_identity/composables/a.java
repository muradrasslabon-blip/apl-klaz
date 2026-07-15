package ebk.ui.payment.kyc.kyc_identity.composables;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + s.e(s.e(s.e(s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("InputVisibilityState(canShowNameInputs=", ", canShowAddressInputs=", ", canShowBirthdayInput=", this.a, this.b);
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.c, ", canShowIdInputs=", this.d, ", canShowUploadButtons=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.e, ", canShowChangeImageButton=", this.f, ", hasSelectableAddresses=");
        return s.y(sbM, this.g, ")");
    }
}
