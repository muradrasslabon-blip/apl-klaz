package ebk.ui.plp.screens_v2.sections.pro_tiers;

import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final a a;
    public final String b;
    public final String c;

    public f(a aVar, String str, String str2) {
        aVar.getClass();
        this.a = aVar;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && n.d(this.b, fVar.b) && n.d(this.c, fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PLPV2ProTierViewState(tier=");
        sb.append(this.a);
        sb.append(", priceInfo=");
        sb.append(this.b);
        sb.append(", featuresTitle=");
        return b0.d(this.c, ")", sb);
    }

    public /* synthetic */ f(a aVar) {
        this(aVar, "", "");
    }
}
