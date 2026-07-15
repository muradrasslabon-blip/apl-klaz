package ebk.ui.payment.kyc.usecase;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends p {
    public final List a;
    public final i b;

    public o(List list, g gVar) {
        list.getClass();
        this.a = list;
        this.b = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.n.d(this.a, oVar.a) && kotlin.jvm.internal.n.d(this.b, oVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        i iVar = this.b;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return "Success(sentItems=" + this.a + ", imageUploadResult=" + this.b + ")";
    }
}
