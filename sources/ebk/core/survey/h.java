package ebk.core.survey;

import com.amazon.aps.shared.analytics.APSEvent;
import ebk.data.entities.models.user_profile.GaUserAccountType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends ebk.ui.base.compose.e {
    public final ebk.core.tracking.meridian.constants.f b;
    public final String c;
    public final String d;
    public final ebk.data.entities.models.user_profile.a e;
    public final GaUserAccountType f;
    public final String g;
    public final String h;
    public final String i;
    public final n j;
    public final String k;

    public h(ebk.core.tracking.meridian.constants.f fVar, String str, String str2, ebk.data.entities.models.user_profile.a aVar, GaUserAccountType gaUserAccountType, String str3, String str4, String str5, n nVar, String str6, int i) {
        fVar = (i & 1) != 0 ? ebk.core.tracking.meridian.constants.f.None : fVar;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        aVar = (i & 8) != 0 ? null : aVar;
        gaUserAccountType = (i & 16) != 0 ? null : gaUserAccountType;
        str3 = (i & 32) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        str5 = (i & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? null : str5;
        nVar = (i & 4096) != 0 ? null : nVar;
        str6 = (i & 8192) != 0 ? null : str6;
        fVar.getClass();
        this.b = fVar;
        this.c = str;
        this.d = str2;
        this.e = aVar;
        this.f = gaUserAccountType;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = nVar;
        this.k = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.b == hVar.b && kotlin.jvm.internal.n.d(this.c, hVar.c) && kotlin.jvm.internal.n.d(this.d, hVar.d) && this.e == hVar.e && this.f == hVar.f && kotlin.jvm.internal.n.d(this.g, hVar.g) && kotlin.jvm.internal.n.d(this.h, hVar.h) && kotlin.jvm.internal.n.d(this.i, hVar.i) && this.j == hVar.j && kotlin.jvm.internal.n.d(this.k, hVar.k);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ebk.data.entities.models.user_profile.a aVar = this.e;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        GaUserAccountType gaUserAccountType = this.f;
        int iHashCode5 = (iHashCode4 + (gaUserAccountType == null ? 0 : gaUserAccountType.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 28629151;
        String str5 = this.i;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        n nVar = this.j;
        int iHashCode9 = (iHashCode8 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        String str6 = this.k;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomTRXSurveyParameters(page=");
        sb.append(this.b);
        sb.append(", categoryL1=");
        sb.append(this.c);
        sb.append(", categoryL2=");
        sb.append(this.d);
        sb.append(", userType=");
        sb.append(this.e);
        sb.append(", sellerType=");
        sb.append(this.f);
        sb.append(", adPostedDateTime=");
        sb.append(this.g);
        sb.append(", productPrice=");
        androidx.compose.material.c.A(sb, this.h, ", adId=null, creationDate=null, multiCat=null, conversationId=null, transactionUuid=", this.i, ", transactionProvider=");
        sb.append(this.j);
        sb.append(", userId=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
