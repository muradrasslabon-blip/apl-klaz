package ebk.core.tracking.meridian.tracking_models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public final String a;
    public final String b;

    public q(Boolean bool, Boolean bool2) {
        String strB = com.adyen.checkout.sessions.core.internal.data.model.c.b(bool);
        String strB2 = com.adyen.checkout.sessions.core.internal.data.model.c.b(bool2);
        this.a = strB;
        this.b = strB2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.n.d(this.a, qVar.a) && kotlin.jvm.internal.n.d(this.b, qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("MeridianPushOptInData(previousValue=", this.a, ", currentValue=", this.b, ")");
    }
}
