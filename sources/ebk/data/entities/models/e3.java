package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e3 {
    public static final d3 Companion = new d3();
    public final String a;
    public final String b;

    public /* synthetic */ e3(int i, String str, String str2) {
        if (1 != (i & 1)) {
            kotlinx.serialization.internal.z0.j(i, 1, c3.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "vip";
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return kotlin.jvm.internal.n.d(this.a, e3Var.a) && kotlin.jvm.internal.n.d(this.b, e3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("TrackMobileDeRequestBody(adId=", this.a, ", type=", this.b, ")");
    }

    public e3(String str) {
        str.getClass();
        this.a = str;
        this.b = "vip";
    }
}
