package ebk.data.entities.models.auth;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {
    public final String c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2) {
        super(str, str2);
        str.getClass();
        str2.getClass();
        this.c = str;
        this.d = str2;
    }

    @Override // ebk.data.entities.models.auth.f
    public final String a() {
        return this.d;
    }

    @Override // ebk.data.entities.models.auth.f
    public final String b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.c, dVar.c) && kotlin.jvm.internal.n.d(this.d, dVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("EbkAuthentication(userId=", this.c, ", userEmail=", this.d, ")");
    }
}
