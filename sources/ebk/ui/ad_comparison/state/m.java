package ebk.ui.ad_comparison.state;

import androidx.appcompat.app.s;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final List a;
    public final k b;
    public final boolean c;
    public final String d;

    public m(List list, k kVar, boolean z, String str) {
        list.getClass();
        this.a = list;
        this.b = kVar;
        this.c = z;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return n.d(this.a, mVar.a) && this.b.equals(mVar.b) && this.c == mVar.c && n.d(this.d, mVar.d);
    }

    public final int hashCode() {
        int iE = s.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AdComparisonViewState(ads=" + this.a + ", toolbarViewState=" + this.b + ", showCtaRow=" + this.c + ", error=" + this.d + ")";
    }
}
