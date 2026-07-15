package ebk.data.entities.models.ad_free_subscription;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h {
    public static final g Companion = new g();
    public final String a;

    public /* synthetic */ h(int i, String str) {
        if ((i & 1) == 0) {
            this.a = "ANDROID";
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && n.d(this.a, ((h) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return s.s("CheckoutSessionRequest(platform=", this.a, ")");
    }

    public h() {
        this.a = "ANDROID";
    }
}
