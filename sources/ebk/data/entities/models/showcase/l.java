package ebk.data.entities.models.showcase;

import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l {
    public static final k Companion = new k();
    public static final kotlin.h[] b = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.returns_warranty.g(22))};
    public final List a;

    public /* synthetic */ l(int i, List list) {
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
        return (obj instanceof l) && n.d(this.a, ((l) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.room.coroutines.f.o("UserShowcaseAdsWrapper(showcaseAds=", ")", this.a);
    }
}
