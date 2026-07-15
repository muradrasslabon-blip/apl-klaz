package coil3.request;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements k {
    public final coil3.k a;
    public final h b;
    public final coil3.decode.h c;
    public final coil3.memory.a d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public p(coil3.k kVar, h hVar, coil3.decode.h hVar2, coil3.memory.a aVar, String str, boolean z, boolean z2) {
        this.a = kVar;
        this.b = hVar;
        this.c = hVar2;
        this.d = aVar;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    @Override // coil3.request.k
    public final h d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.n.d(this.a, pVar.a) && kotlin.jvm.internal.n.d(this.b, pVar.b) && this.c == pVar.c && kotlin.jvm.internal.n.d(this.d, pVar.d) && kotlin.jvm.internal.n.d(this.e, pVar.e) && this.f == pVar.f && this.g == pVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        coil3.memory.a aVar = this.d;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + androidx.appcompat.app.s.e((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }

    @Override // coil3.request.k
    public final coil3.k l() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResult(image=");
        sb.append(this.a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", dataSource=");
        sb.append(this.c);
        sb.append(", memoryCacheKey=");
        sb.append(this.d);
        sb.append(", diskCacheKey=");
        androidx.room.coroutines.f.z(this.e, ", isSampled=", ", isPlaceholderCached=", sb, this.f);
        return androidx.appcompat.app.s.y(sb, this.g, ")");
    }
}
