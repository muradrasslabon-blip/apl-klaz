package ebk.ui.pnp.pro_package.state;

import kotlin.jvm.internal.n;
import kotlinx.serialization.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {
    public static final b Companion = new b();
    public final String a;
    public final String b;

    public /* synthetic */ c(int i, String str, String str2) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && n.d(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.compose.material.c.i("ProPackageDetail(title=", this.a, ", hint=", this.b, ")");
    }

    public c(String str) {
        this.a = str;
        this.b = null;
    }

    public c(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
