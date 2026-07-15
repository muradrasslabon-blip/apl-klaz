package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i4 {
    public static final h4 Companion = new h4();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ i4(String str, String str2, String str3, String str4, int i) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) obj;
        return kotlin.jvm.internal.n.d(this.a, i4Var.a) && kotlin.jvm.internal.n.d(this.b, i4Var.b) && kotlin.jvm.internal.n.d(this.c, i4Var.c) && kotlin.jvm.internal.n.d(this.d, i4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return androidx.compose.material.c.l(androidx.camera.camera2.pipe.g1.w("WebPaymentResult(orderId=", this.a, ", paymentWebUrl=", this.b, ", successUrl="), this.c, ", cancelUrl=", this.d, ")");
    }
}
