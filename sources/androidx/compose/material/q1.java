package androidx.compose.material;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q1 {
    public final androidx.compose.foundation.shape.e a;
    public final androidx.compose.foundation.shape.e b;
    public final androidx.compose.foundation.shape.e c;

    public q1() {
        androidx.compose.foundation.shape.e eVarA = androidx.compose.foundation.shape.f.a(4.0f);
        androidx.compose.foundation.shape.e eVarA2 = androidx.compose.foundation.shape.f.a(4.0f);
        androidx.compose.foundation.shape.e eVarA3 = androidx.compose.foundation.shape.f.a(BitmapDescriptorFactory.HUE_RED);
        this.a = eVarA;
        this.b = eVarA2;
        this.c = eVarA3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return kotlin.jvm.internal.n.d(this.a, q1Var.a) && kotlin.jvm.internal.n.d(this.b, q1Var.b) && kotlin.jvm.internal.n.d(this.c, q1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.a + ", medium=" + this.b + ", large=" + this.c + ')';
    }
}
