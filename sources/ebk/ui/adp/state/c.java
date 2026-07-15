package ebk.ui.adp.state;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final String a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ c(int i, String str, boolean z) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && this.b == cVar.b && this.c == cVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return s.y(com.adyen.checkout.components.core.internal.data.model.i.l("ADPDescriptionViewState(description=", this.a, ", isExpanded=", this.b, ", hasExternalLink="), this.c, ")");
    }

    public c(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }
}
