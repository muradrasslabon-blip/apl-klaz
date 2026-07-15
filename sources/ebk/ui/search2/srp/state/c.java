package ebk.ui.search2.srp.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final boolean a;
    public final boolean b;
    public final String c;

    public c(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && this.c.equals(cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return b0.d(this.c, ")", i.m("SRPStickyStateViewState(isCtaVisible=", ", isCtaLoading=", ", ctaText=", this.a, this.b));
    }
}
