package okhttp3.internal.connection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    public final s a;
    public final s b;
    public final Throwable c;

    public /* synthetic */ r(s sVar, c cVar, Throwable th, int i) {
        this(sVar, (i & 2) != 0 ? null : cVar, (i & 4) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.n.d(this.a, rVar.a) && kotlin.jvm.internal.n.d(this.b, rVar.b) && kotlin.jvm.internal.n.d(this.c, rVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        s sVar = this.b;
        int iHashCode2 = (iHashCode + (sVar == null ? 0 : sVar.hashCode())) * 31;
        Throwable th = this.c;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.a + ", nextPlan=" + this.b + ", throwable=" + this.c + ')';
    }

    public r(s sVar, s sVar2, Throwable th) {
        this.a = sVar;
        this.b = sVar2;
        this.c = th;
    }
}
