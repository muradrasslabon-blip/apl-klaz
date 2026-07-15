package ebk.data.entities.models.ad.pro_quota;

import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.ad.b8;
import java.util.Map;
import kotlin.collections.h0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class y {
    public static final x Companion = new x();
    public static final kotlin.h[] g;
    public final String a;
    public final String b;
    public final q c;
    public final q d;
    public final v e;
    public final Map f;

    static {
        kotlin.k kVar = kotlin.k.PUBLICATION;
        g = new kotlin.h[]{null, null, kotlin.j.e(kVar, new b8(14)), kotlin.j.e(kVar, new b8(15)), kotlin.j.e(kVar, new b8(16)), kotlin.j.e(kVar, new b8(17))};
    }

    public /* synthetic */ y(int i, String str, String str2, q qVar, q qVar2, v vVar, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = qVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = qVar2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = vVar;
        }
        if ((i & 32) == 0) {
            this.f = h0.a;
        } else {
            this.f = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.n.d(this.a, yVar.a) && kotlin.jvm.internal.n.d(this.b, yVar.b) && this.c == yVar.c && this.d == yVar.d && this.e == yVar.e && kotlin.jvm.internal.n.d(this.f, yVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        q qVar = this.c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        q qVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (qVar2 == null ? 0 : qVar2.hashCode())) * 31;
        v vVar = this.e;
        return this.f.hashCode() + ((iHashCode4 + (vVar != null ? vVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("QuotaValidationResponse(title=", this.a, ", description=", this.b, ", primaryActionType=");
        sbW.append(this.c);
        sbW.append(", secondaryActionType=");
        sbW.append(this.d);
        sbW.append(", reasonCode=");
        sbW.append(this.e);
        sbW.append(", placeholders=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
