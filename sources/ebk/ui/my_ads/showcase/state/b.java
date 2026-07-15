package ebk.ui.my_ads.showcase.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final List f;

    public b(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List list) {
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && n.d(this.f, bVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + s.e(s.e(s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbM = i.m("ManageShowcaseViewState(isLoading=", ", isEmptyShowcaseViewVisible=", ", isSaveButtonEnabled=", this.a, this.b);
        i.C(sbM, this.c, ", isMaxLimitExceededViewVisible=", this.d, ", isSaveButtonConfirmationInProgress=");
        sbM.append(this.e);
        sbM.append(", showcaseAds=");
        sbM.append(this.f);
        sbM.append(")");
        return sbM.toString();
    }
}
