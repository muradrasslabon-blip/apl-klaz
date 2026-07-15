package ebk.ui.book_features_pay.state;

import androidx.appcompat.app.s;
import ebk.data.entities.models.i4;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final List a;
    public final boolean b;
    public final i4 c;

    public a(List list, boolean z, i4 i4Var) {
        list.getClass();
        this.a = list;
        this.b = z;
        this.c = i4Var;
    }

    public static a a(a aVar, List list, i4 i4Var, int i) {
        if ((i & 1) != 0) {
            list = aVar.a;
        }
        boolean z = (i & 2) != 0 ? aVar.b : true;
        if ((i & 4) != 0) {
            i4Var = aVar.c;
        }
        aVar.getClass();
        list.getClass();
        return new a(list, z, i4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b == aVar.b && n.d(this.c, aVar.c);
    }

    public final int hashCode() {
        int iE = s.e(this.a.hashCode() * 31, 31, this.b);
        i4 i4Var = this.c;
        return iE + (i4Var == null ? 0 : i4Var.hashCode());
    }

    public final String toString() {
        return "BookFeaturesPaymentModelState(paymentItems=" + this.a + ", isLoading=" + this.b + ", paymentResult=" + this.c + ")";
    }
}
