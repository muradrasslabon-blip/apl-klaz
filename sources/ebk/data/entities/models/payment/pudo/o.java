package ebk.data.entities.models.payment.pudo;

import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {
    public static final n Companion = new n();
    public static final kotlin.h[] b = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.payment.dispute.i(28))};
    public final List a;

    public /* synthetic */ o(int i, List list) {
        if ((i & 1) == 0) {
            this.a = g0.a;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && kotlin.jvm.internal.n.d(this.a, ((o) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("PudoLocationSearchResponse(locations=", ")", this.a);
    }
}
