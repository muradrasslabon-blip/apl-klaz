package ebk.data.entities.models.ad.capping;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final h Companion = new h();
    public final f a;

    public /* synthetic */ i(int i, f fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = fVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && n.d(this.a, ((i) obj).a);
    }

    public final int hashCode() {
        f fVar = this.a;
        if (fVar == null) {
            return 0;
        }
        return fVar.hashCode();
    }

    public final String toString() {
        return "AdCappingReasons(quotaLimitReached=" + this.a + ")";
    }
}
