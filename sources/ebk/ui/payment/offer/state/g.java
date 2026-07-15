package ebk.ui.payment.offer.state;

import androidx.camera.camera2.pipe.g1;
import com.ebay.kleinanzeigen.R;
import ebk.design.compose.components.icons.KdsIconography;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final String a;
    public final String b;
    public final KdsIconography.DrawableRes c;

    public g(KdsIconography.DrawableRes drawableRes, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = drawableRes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a) && this.b.equals(gVar.b) && this.c.equals(gVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(R.drawable.kds_ic_bulb) + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("NudgeBannerState(title=", this.a, ", text=", this.b, ", icon=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
