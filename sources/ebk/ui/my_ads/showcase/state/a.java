package ebk.ui.my_ads.showcase.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final List e;
    public final List f;

    public a(boolean z, boolean z2, boolean z3, boolean z4, List list, List list2) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = list;
        this.f = list2;
    }

    public static a a(a aVar, boolean z, List list, List list2, int i) {
        boolean z2 = (i & 1) != 0 ? aVar.a : false;
        if ((i & 2) != 0) {
            z = aVar.b;
        }
        boolean z3 = z;
        boolean z4 = (i & 4) != 0 ? aVar.c : true;
        boolean z5 = (i & 8) != 0 ? aVar.d : true;
        if ((i & 16) != 0) {
            list = aVar.e;
        }
        List list3 = list;
        if ((i & 32) != 0) {
            list2 = aVar.f;
        }
        aVar.getClass();
        return new a(z2, z3, z4, z5, list3, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e.equals(aVar.e) && this.f.equals(aVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + s.d(s.e(s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbM = i.m("ManageShowcaseModelState(isLoading=", ", isRedrawRequested=", ", areShowcaseAdsLoaded=", this.a, this.b);
        i.C(sbM, this.c, ", isConfirmationInProgress=", this.d, ", localShowcaseAds=");
        sbM.append(this.e);
        sbM.append(", remoteShowcaseAds=");
        sbM.append(this.f);
        sbM.append(")");
        return sbM.toString();
    }
}
