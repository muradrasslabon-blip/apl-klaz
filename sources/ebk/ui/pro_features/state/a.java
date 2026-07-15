package ebk.ui.pro_features.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final KdsIconography a;
    public final Integer b;
    public final float c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ a(KdsIconography.DrawableRes drawableRes, Integer num, float f, String str, String str2, String str3, String str4, int i) {
        this((i & 1) != 0 ? null : drawableRes, (i & 2) != 0 ? null : num, (i & 4) != 0 ? 1.0f : f, (i & 8) != 0 ? null : str, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? null : str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && n.d(this.b, aVar.b) && Float.compare(this.c, aVar.c) == 0 && n.d(this.d, aVar.d) && n.d(this.e, aVar.e) && n.d(this.f, aVar.f) && n.d(this.g, aVar.g);
    }

    public final int hashCode() {
        KdsIconography kdsIconography = this.a;
        int iHashCode = (kdsIconography == null ? 0 : kdsIconography.hashCode()) * 31;
        Integer num = this.b;
        int iB = s.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str = this.d;
        int iC = g1.c(g1.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f);
        String str2 = this.g;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureDetailViewItem(icon=");
        sb.append(this.a);
        sb.append(", picture=");
        sb.append(this.b);
        sb.append(", illustrationHeightMultiplicator=");
        sb.append(this.c);
        sb.append(", header=");
        sb.append(this.d);
        sb.append(", title=");
        androidx.compose.material.c.A(sb, this.e, ", description=", this.f, ", priceInfo=");
        return b0.d(this.g, ")", sb);
    }

    public a(KdsIconography kdsIconography, Integer num, float f, String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        this.a = kdsIconography;
        this.b = num;
        this.c = f;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }
}
