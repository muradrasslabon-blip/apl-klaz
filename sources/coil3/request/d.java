package coil3.request;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements k {
    public final coil3.k a;
    public final h b;
    public final Throwable c;

    public d(coil3.k kVar, h hVar, Throwable th) {
        this.a = kVar;
        this.b = hVar;
        this.c = th;
    }

    @Override // coil3.request.k
    public final h d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.n.d(this.a, dVar.a) && kotlin.jvm.internal.n.d(this.b, dVar.b) && this.c.equals(dVar.c);
    }

    public final int hashCode() {
        coil3.k kVar = this.a;
        int iHashCode = kVar == null ? 0 : kVar.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // coil3.request.k
    public final coil3.k l() {
        return this.a;
    }

    public final String toString() {
        return "ErrorResult(image=" + this.a + ", request=" + this.b + ", throwable=" + this.c + ")";
    }
}
