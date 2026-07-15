package ebk.ui.payment.dispute.create_dispute.state;

import androidx.appcompat.app.s;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final List a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public f(List list, boolean z, boolean z2, boolean z3, boolean z4) {
        list.getClass();
        this.a = list;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n.d(this.a, fVar.a) && this.b == fVar.b && this.c == fVar.c && this.d == fVar.d && this.e == fVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + s.e(s.e(s.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreateDisputeImageUploadScreenViewState(selectedImages=");
        sb.append(this.a);
        sb.append(", isLoadingForUploadingImage=");
        sb.append(this.b);
        sb.append(", isUploadDisputeImageButtonEnabled=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.c, ", hasValidationError=", this.d, ", isSnadPriorityDispute=");
        return s.y(sb, this.e, ")");
    }
}
