package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class q1 {
    public static final p1 Companion = new p1();
    public static final kotlin.h[] h = {null, null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.multiple_startpage.g(13)), null, null};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final n2 e;
    public final String f;
    public final int g;

    public /* synthetic */ q1(int i, String str, String str2, String str3, String str4, n2 n2Var, String str5, int i2) {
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
        if ((i & 16) == 0) {
            this.e = n2.UNKNOWN;
        } else {
            this.e = n2Var;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = 0;
        } else {
            this.g = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return kotlin.jvm.internal.n.d(this.a, q1Var.a) && kotlin.jvm.internal.n.d(this.b, q1Var.b) && kotlin.jvm.internal.n.d(this.c, q1Var.c) && kotlin.jvm.internal.n.d(this.d, q1Var.d) && this.e == q1Var.e && kotlin.jvm.internal.n.d(this.f, q1Var.f) && this.g == q1Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + androidx.camera.camera2.pipe.g1.c((this.e.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("PaymentDetails(accountName=", this.a, ", bic=", this.b, ", expiration=");
        androidx.compose.material.c.A(sbW, this.c, ", iban=", this.d, ", paymentMethod=");
        sbW.append(this.e);
        sbW.append(", reference=");
        sbW.append(this.f);
        sbW.append(", totalInEuroCent=");
        return androidx.appcompat.app.s.n(this.g, ")", sbW);
    }
}
