package ebk.data.entities.models.organic_ad_tracking;

import java.util.List;
import kotlin.h;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class c {
    public static final b Companion = new b();
    public static final h[] b = {j.e(k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(1))};
    public final List a;

    public /* synthetic */ c(int i, List list) {
        if (1 == (i & 1)) {
            this.a = list;
        } else {
            z0.j(i, 1, a.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && n.d(this.a, ((c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("OrganicAdTrackingBatch(events=", ")", this.a);
    }

    public c(List list) {
        this.a = list;
    }
}
