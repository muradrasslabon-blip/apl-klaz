package ebk.ui.payment.kyc.state;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Integer a;
    public final h b;
    public final boolean c;
    public final Boolean d;

    public a(Integer num, h hVar, boolean z, Boolean bool) {
        hVar.getClass();
        this.a = num;
        this.b = hVar;
        this.c = z;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c && n.d(this.d, aVar.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iE = s.e((this.b.hashCode() + ((num == null ? 0 : num.hashCode()) * 31)) * 31, 31, this.c);
        Boolean bool = this.d;
        return iE + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "KYCActivityViewState(toolbarTitle=" + this.a + ", currentStep=" + this.b + ", isPhoneVerificationLoading=" + this.c + ", shouldShowSurveyButton=" + this.d + ")";
    }

    public /* synthetic */ a() {
        this(null, h.LOADING, false, null);
    }
}
