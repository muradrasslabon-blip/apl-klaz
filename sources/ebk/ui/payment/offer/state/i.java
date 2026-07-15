package ebk.ui.payment.offer.state;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public final boolean a;
    public final String b;
    public final String c;

    public i(boolean z, String str, String str2) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && kotlin.jvm.internal.n.d(this.b, iVar.b) && kotlin.jvm.internal.n.d(this.c, iVar.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return b0.d(this.c, ")", com.adyen.checkout.components.core.internal.data.model.i.n("PromotionState(isVisible=", this.a, ", text=", this.b, ", clickableText="));
    }

    public /* synthetic */ i() {
        this(false, null, null);
    }
}
