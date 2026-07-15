package ebk.data.entities.models.ad.pro_quota;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f0 {
    public static final e0 Companion = new e0();
    public final String a;
    public final String b;
    public final String c;
    public final i d;
    public final l e;

    public /* synthetic */ f0(int i, String str, String str2, String str3, i iVar, l lVar) {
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = iVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = lVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return kotlin.jvm.internal.n.d(this.a, f0Var.a) && kotlin.jvm.internal.n.d(this.b, f0Var.b) && kotlin.jvm.internal.n.d(this.c, f0Var.c) && kotlin.jvm.internal.n.d(this.d, f0Var.d) && kotlin.jvm.internal.n.d(this.e, f0Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        i iVar = this.d;
        int iHashCode4 = (iHashCode3 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        l lVar = this.e;
        return iHashCode4 + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("UserQuotaAccount(userId=", this.a, ", bizAccountId=", this.b, ", productType=");
        sbW.append(this.c);
        sbW.append(", allowance=");
        sbW.append(this.d);
        sbW.append(", usage=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
