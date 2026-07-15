package de.kleinanzeigen.liberty.pro_seller.data;

import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;
import kotlinx.serialization.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class f implements de.kleinanzeigen.liberty.remote.b {
    public static final e Companion = new e();
    public Boolean a;
    public Boolean b;
    public Boolean c;
    public Integer d;
    public Integer e;
    public de.kleinanzeigen.liberty.model.f f;
    public Integer g;

    @Override // de.kleinanzeigen.liberty.remote.b
    public final Boolean a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n.d(this.a, fVar.a) && n.d(this.b, fVar.b) && n.d(this.c, fVar.c) && n.d(this.d, fVar.d) && n.d(this.e, fVar.e) && this.f == fVar.f && n.d(this.g, fVar.g);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        de.kleinanzeigen.liberty.model.f fVar = this.f;
        int iHashCode6 = (iHashCode5 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Integer num3 = this.g;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.a;
        Boolean bool2 = this.b;
        Boolean bool3 = this.c;
        Integer num = this.d;
        Integer num2 = this.e;
        de.kleinanzeigen.liberty.model.f fVar = this.f;
        Integer num3 = this.g;
        StringBuilder sb = new StringBuilder("ProSellerRemoteSettings(usePrefetching=");
        sb.append(bool);
        sb.append(", isFullWidth=");
        sb.append(bool2);
        sb.append(", isHideOnFailedLoad=");
        sb.append(bool3);
        sb.append(", refreshOnImages=");
        sb.append(num);
        sb.append(", loadBefore=");
        sb.append(num2);
        sb.append(", layoutName=");
        sb.append(fVar);
        sb.append(", prefetchPriority=");
        return i.i(sb, num3, ")");
    }
}
