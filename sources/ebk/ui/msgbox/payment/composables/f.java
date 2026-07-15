package ebk.ui.msgbox.payment.composables;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final int a;
    public final boolean b;
    public final Function0 c;

    public f(Function0 function0, boolean z, int i) {
        function0.getClass();
        this.a = i;
        this.b = z;
        this.c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && this.b == fVar.b && kotlin.jvm.internal.n.d(this.c, fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(Integer.hashCode(this.a) * 31, 31, true), 31, this.b);
    }

    public final String toString() {
        return "PaymentBannerUiState(bannerText=" + this.a + ", showSEPA=true, showInfoIcon=" + this.b + ", onBannerClick=" + this.c + ")";
    }
}
