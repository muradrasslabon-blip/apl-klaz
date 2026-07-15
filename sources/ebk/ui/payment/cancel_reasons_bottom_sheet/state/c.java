package ebk.ui.payment.cancel_reasons_bottom_sheet.state;

import ebk.ui.payment.e;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final e a;
    public final List b;

    public c(e eVar, List list) {
        eVar.getClass();
        list.getClass();
        this.a = eVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && n.d(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CancelReasonsBottomSheetViewState(cancelReason=" + this.a + ", cancelReasonItems=" + this.b + ")";
    }
}
