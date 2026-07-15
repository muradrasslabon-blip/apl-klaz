package ebk.data.entities.models.adp;

import androidx.camera.camera2.adapter.b0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final h Companion = new h();
    public final f a;
    public final l b;
    public final String c;

    public /* synthetic */ i(int i, f fVar, l lVar, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = fVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = lVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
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
        f fVar = this.a;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        l lVar = this.b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatinumAdInformation(adDetails=");
        sb.append(this.a);
        sb.append(", advertiserInfo=");
        sb.append(this.b);
        sb.append(", clickOut=");
        return b0.d(this.c, ")", sb);
    }
}
