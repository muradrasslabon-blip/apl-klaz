package ebk.data.entities.models.post_ad_ai;

import androidx.camera.camera2.pipe.g1;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r {
    public static final q Companion = new q();
    public final String a;
    public final String b;
    public final l c;
    public final String d;

    public /* synthetic */ r(int i, String str, String str2, l lVar, String str3) {
        if (15 != (i & 15)) {
            z0.j(i, 15, p.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = lVar;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.n.d(this.a, rVar.a) && kotlin.jvm.internal.n.d(this.b, rVar.b) && kotlin.jvm.internal.n.d(this.c, rVar.c) && kotlin.jvm.internal.n.d(this.d, rVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        l lVar = this.c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("PostAdAIGenerationResponse(title=", this.a, ", description=", this.b, ", category=");
        sbW.append(this.c);
        sbW.append(", abTestGroup=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
