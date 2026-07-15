package ebk.ui.webview.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final boolean g;

    public b(int i, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = i;
        this.e = z3;
        this.f = str2;
        this.g = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e && n.d(this.f, bVar.f) && this.g == bVar.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iE = s.e(s.c(this.d, s.e(s.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
        String str2 = this.f;
        return Boolean.hashCode(this.g) + ((iE + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbL = i.l("WebViewState(url=", this.a, ", showLoadingIndicator=", this.b, ", showToolbar=");
        i.B(sbL, this.c, ", toolbarTitleRes=", this.d, ", showTitle=");
        i.v(", previousUrl=", this.f, ", isLoading=", sbL, this.e);
        return s.y(sbL, this.g, ")");
    }
}
