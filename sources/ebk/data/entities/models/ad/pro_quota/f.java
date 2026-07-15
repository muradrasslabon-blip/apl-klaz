package ebk.data.entities.models.ad.pro_quota;

import ebk.data.entities.models.ad.b8;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {
    public static final e Companion = new e();
    public static final kotlin.h[] e = {null, kotlin.j.e(kotlin.k.PUBLICATION, new b8(9)), null, null};
    public final boolean a;
    public final z b;
    public final String c;
    public final o d;

    public /* synthetic */ f(int i, boolean z, z zVar, String str, o oVar) {
        this.a = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = zVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = oVar;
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
        return this.a == fVar.a && this.b == fVar.b && kotlin.jvm.internal.n.d(this.c, fVar.c) && kotlin.jvm.internal.n.d(this.d, fVar.d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        z zVar = this.b;
        int iHashCode2 = (iHashCode + (zVar == null ? 0 : zVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        o oVar = this.d;
        return iHashCode3 + (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "ProQuotaDetails(isCatPro=" + this.a + ", subProductType=" + this.b + ", categoryCluster=" + this.c + ", quotaUsageAccounts=" + this.d + ")";
    }
}
