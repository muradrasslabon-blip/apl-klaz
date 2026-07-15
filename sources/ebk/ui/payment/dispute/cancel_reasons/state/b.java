package ebk.ui.payment.dispute.cancel_reasons.state;

import androidx.appcompat.app.s;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final boolean a;
    public final List b;
    public final boolean c;

    public b(List list, boolean z, boolean z2) {
        list.getClass();
        this.a = z;
        this.b = list;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && n.d(this.b, bVar.b) && this.c == bVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + s.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisputeCancelReasonsViewState(isLoading=");
        sb.append(this.a);
        sb.append(", disputeCancelReasons=");
        sb.append(this.b);
        sb.append(", showMoreInfoSection=");
        return s.y(sb, this.c, ")");
    }
}
