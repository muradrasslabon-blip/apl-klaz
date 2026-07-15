package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    public final Object a;
    public final j b;
    public final kotlin.jvm.functions.n c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ r(Object obj, j jVar, kotlin.jvm.functions.n nVar, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : jVar, (i & 4) != 0 ? null : nVar, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static r a(r rVar, j jVar, Throwable th, int i) {
        Object obj = rVar.a;
        if ((i & 2) != 0) {
            jVar = rVar.b;
        }
        j jVar2 = jVar;
        kotlin.jvm.functions.n nVar = rVar.c;
        Object obj2 = rVar.d;
        if ((i & 16) != 0) {
            th = rVar.e;
        }
        return new r(obj, jVar2, nVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.n.d(this.a, rVar.a) && kotlin.jvm.internal.n.d(this.b, rVar.b) && kotlin.jvm.internal.n.d(this.c, rVar.c) && kotlin.jvm.internal.n.d(this.d, rVar.d) && kotlin.jvm.internal.n.d(this.e, rVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        j jVar = this.b;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        kotlin.jvm.functions.n nVar = this.c;
        int iHashCode3 = (iHashCode2 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public r(Object obj, j jVar, kotlin.jvm.functions.n nVar, Object obj2, Throwable th) {
        this.a = obj;
        this.b = jVar;
        this.c = nVar;
        this.d = obj2;
        this.e = th;
    }
}
