package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h3 {
    public static final g3 Companion = new g3();
    public final String a;
    public final String b;

    public /* synthetic */ h3(int i, String str, String str2) {
        if (3 != (i & 3)) {
            kotlinx.serialization.internal.z0.j(i, 3, f3.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return kotlin.jvm.internal.n.d(this.a, h3Var.a) && kotlin.jvm.internal.n.d(this.b, h3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("TrackSellerWebsiteClickedRequestBody(url=", this.a, ", sellerId=", this.b, ")");
    }

    public h3(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }
}
