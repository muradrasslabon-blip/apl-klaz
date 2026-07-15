package ebk.data.entities.models.messagebox;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d1 {
    public final String a;
    public final String b;
    public final Map c;

    public d1(String str, String str2, Map map) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return kotlin.jvm.internal.n.d(this.a, d1Var.a) && kotlin.jvm.internal.n.d(this.b, d1Var.b) && this.c.equals(d1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("ReplyToSellerDetails(message=", this.a, ", adId=", this.b, ", contactFields=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
