package ebk.data.entities.models.showcase;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final h Companion = new h();
    public final Integer a;
    public final Integer b;
    public final l c;

    public /* synthetic */ i(int i, Integer num, Integer num2, l lVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return n.d(this.a, iVar.a) && n.d(this.b, iVar.b) && n.d(this.c, iVar.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        l lVar = this.c;
        return iHashCode2 + (lVar != null ? lVar.a.hashCode() : 0);
    }

    public final String toString() {
        return "UserShowcaseAds(adCount=" + this.a + ", adLimit=" + this.b + ", showcaseAdsWrapper=" + this.c + ")";
    }
}
