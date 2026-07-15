package ebk.ui.bundle_stripe_payment.state;

import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import androidx.room.coroutines.f;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final String b;
    public final String c;

    public b(String str, String str2, String str3) {
        f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && n.d(this.b, bVar.b) && n.d(this.c, bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return b0.d(this.c, ")", g1.w("WebViewConfig(webUrl=", this.a, ", successUrl=", this.b, ", cancelUrl="));
    }
}
