package ebk.data.entities.models.insertion_fee;

import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {
    public static final b Companion = new b();
    public final String a;
    public final String b;
    public final f c;

    public /* synthetic */ c(int i, String str, String str2, f fVar) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = fVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && n.d(this.b, cVar.b) && n.d(this.c, cVar.c);
    }

    public final int hashCode() {
        int iC = g1.c(this.a.hashCode() * 31, 31, this.b);
        f fVar = this.c;
        return iC + (fVar == null ? 0 : fVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = g1.w("InsertionFee(articleId=", this.a, ", price=", this.b, ", reason=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
