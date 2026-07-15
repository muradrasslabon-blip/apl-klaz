package ebk.data.entities.models.bundle;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {
    public static final n Companion = new n();
    public final double a;
    public final String b;
    public final String c;

    public /* synthetic */ o(int i, double d, String str, String str2) {
        this.a = (i & 1) == 0 ? 0.0d : d;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Double.compare(this.a, oVar.a) == 0 && kotlin.jvm.internal.n.d(this.b, oVar.b) && kotlin.jvm.internal.n.d(this.c, oVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(Double.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Amount(value=");
        sb.append(this.a);
        sb.append(", localizedValue=");
        sb.append(this.b);
        return androidx.compose.material.c.k(sb, ", currency=", this.c, ")");
    }

    public o() {
        this.a = 0.0d;
        this.b = "";
        this.c = "";
    }
}
