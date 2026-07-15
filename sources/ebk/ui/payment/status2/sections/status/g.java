package ebk.ui.payment.status2.sections.status;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final f a;
    public final d b;
    public final kotlinx.collections.immutable.implementations.immutableList.a c;

    public g(f fVar, d dVar, kotlinx.collections.immutable.implementations.immutableList.a aVar) {
        aVar.getClass();
        this.a = fVar;
        this.b = dVar;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && this.b.equals(gVar.b) && n.d(this.c, gVar.c);
    }

    public final int hashCode() {
        f fVar = this.a;
        int iHashCode = fVar == null ? 0 : fVar.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "PaymentStatusViewState(heading=" + this.a + ", adInfo=" + this.b + ", buttons=" + this.c + ")";
    }
}
