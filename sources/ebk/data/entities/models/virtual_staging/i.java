package ebk.data.entities.models.virtual_staging;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final h Companion = new h();
    public static final kotlin.h[] b = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.user_targeting.m(5))};
    public final List a;

    public /* synthetic */ i(int i, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && kotlin.jvm.internal.n.d(this.a, ((i) obj).a);
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("VirtualStagingResponse(images=", ")", this.a);
    }
}
