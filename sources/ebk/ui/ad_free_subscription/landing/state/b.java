package ebk.ui.ad_free_subscription.landing.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public b(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public static b a(b bVar, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = bVar.a;
        }
        if ((i & 2) != 0) {
            z2 = bVar.b;
        }
        if ((i & 4) != 0) {
            z3 = bVar.c;
        }
        bVar.getClass();
        return new b(z, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + s.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return s.y(i.m("AdFreeSubscriptionLandingViewModelState(isLoggedIn=", ", isSubscribed=", ", wasAuthenticationTriggeredForSubscription=", this.a, this.b), this.c, ")");
    }
}
