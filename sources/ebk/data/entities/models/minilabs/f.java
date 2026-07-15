package ebk.data.entities.models.minilabs;

import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {
    public static final e Companion = new e();
    public static final kotlin.h[] b = {j.e(k.PUBLICATION, new ebk.data.entities.models.messagebox.a(27))};
    public final List a;

    public /* synthetic */ f(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            z0.j(i, 1, d.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && n.d(this.a, ((f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("MiniLabsResponse(assignments=", ")", this.a);
    }
}
