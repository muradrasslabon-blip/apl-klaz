package ebk.ui.post_ad.state.view.dialogs;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.ad.AdViewport;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final AdViewport f;
    public final String g;
    public final String h;
    public final n i;
    public final String j;

    public m(boolean z, boolean z2, boolean z3, boolean z4, String str, AdViewport adViewport, String str2, String str3, n nVar, String str4) {
        androidx.room.coroutines.f.x(str2, str3, str4);
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = str;
        this.f = adViewport;
        this.g = str2;
        this.h = str3;
        this.i = nVar;
        this.j = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && this.b == mVar.b && this.c == mVar.c && this.d == mVar.d && kotlin.jvm.internal.n.d(this.e, mVar.e) && kotlin.jvm.internal.n.d(this.f, mVar.f) && kotlin.jvm.internal.n.d(this.g, mVar.g) && kotlin.jvm.internal.n.d(this.h, mVar.h) && kotlin.jvm.internal.n.d(this.i, mVar.i) && kotlin.jvm.internal.n.d(this.j, mVar.j);
    }

    public final int hashCode() {
        int iE = s.e(s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        AdViewport adViewport = this.f;
        return this.j.hashCode() + ((this.i.hashCode() + g1.c(g1.c((iHashCode + (adViewport != null ? adViewport.hashCode() : 0)) * 31, 31, this.g), 31, this.h)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("PostAdSuccessViewState(isPostMoreAdsButtonVisible=", ", isActivateBuyerProtectionButtonVisible=", ", isEditAdButtonVisible=", this.a, this.b);
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.c, ", isActivateBuyNowButtonVisible=", this.d, ", imageUrl=");
        sbM.append(this.e);
        sbM.append(", imageViewPort=");
        sbM.append(this.f);
        sbM.append(", locationName=");
        androidx.compose.material.c.A(sbM, this.g, ", adTitle=", this.h, ", subDescription=");
        sbM.append(this.i);
        sbM.append(", priceText=");
        sbM.append(this.j);
        sbM.append(")");
        return sbM.toString();
    }
}
