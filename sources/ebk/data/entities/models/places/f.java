package ebk.data.entities.models.places;

import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {
    public static final e Companion = new e();
    public static final kotlin.h[] c = {null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.payment.pudo.s(6))};
    public final String a;
    public final List b;

    public /* synthetic */ f(String str, int i, List list) {
        this.a = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.b = g0.a;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.n.d(this.a, fVar.a) && kotlin.jvm.internal.n.d(this.b, fVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return com.adyen.checkout.components.core.internal.data.model.i.e("AutocompleteApiResponseData(sessionId=", this.a, ", suggestions=", ")", this.b);
    }
}
