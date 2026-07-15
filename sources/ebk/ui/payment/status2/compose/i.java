package ebk.ui.payment.status2.compose;

import androidx.appcompat.app.s;
import androidx.compose.ui.graphics.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public final long a;

    public i(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && w.c(this.a, ((i) obj).a);
    }

    public final int hashCode() {
        int i = w.k;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return s.s("SegmentStyle(color=", w.i(this.a), ")");
    }
}
