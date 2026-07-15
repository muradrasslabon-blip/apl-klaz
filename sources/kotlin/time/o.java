package kotlin.time;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements Comparable {
    public final long a;

    public static long a(long j) {
        long jB = n.b();
        e eVar = e.NANOSECONDS;
        eVar.getClass();
        return (1 | (j - 1)) == Long.MAX_VALUE ? b.i(k.f(j)) : k.k(jB, j, eVar);
    }

    public static final long b(long j, long j2) {
        int i = n.b;
        e eVar = e.NANOSECONDS;
        eVar.getClass();
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j - 1)) == Long.MAX_VALUE ? k.f(j) : k.k(j, j2, eVar);
        }
        if (j != j2) {
            return b.i(k.f(j2));
        }
        p pVar = b.b;
        return 0L;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        return b.c(b(this.a, oVar.a), 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.a == ((o) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.a + ')';
    }
}
