package ebk.ui.payment.dispute.timeline.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s1 implements z1 {
    public static final r1 Companion = new r1();
    public static final kotlin.h[] g = {kotlin.j.e(kotlin.k.PUBLICATION, new c1(6)), null, null, null, null, null};
    public final ebk.data.entities.models.payment.dispute.v1 a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ s1(int i, ebk.data.entities.models.payment.dispute.v1 v1Var, String str, String str2, String str3, String str4, String str5) {
        if (1 != (i & 1)) {
            kotlinx.serialization.internal.z0.j(i, 1, q1.a.getDescriptor());
            throw null;
        }
        this.a = v1Var;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = "";
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return this.a == s1Var.a && kotlin.jvm.internal.n.d(this.b, s1Var.b) && kotlin.jvm.internal.n.d(this.c, s1Var.c) && kotlin.jvm.internal.n.d(this.d, s1Var.d) && kotlin.jvm.internal.n.d(this.e, s1Var.e) && kotlin.jvm.internal.n.d(this.f, s1Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisputeProcessSurvey(type=");
        sb.append(this.a);
        sb.append(", surveyHint=");
        sb.append(this.b);
        sb.append(", resolution=");
        androidx.compose.material.c.A(sb, this.c, ", resolutionType=", this.d, ", userId=");
        return androidx.compose.material.c.l(sb, this.e, ", productPriceInEuroCents=", this.f, ")");
    }

    public s1(ebk.data.entities.models.payment.dispute.v1 v1Var, String str, String str2, String str3, String str4, String str5) {
        v1Var.getClass();
        str4.getClass();
        this.a = v1Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }
}
