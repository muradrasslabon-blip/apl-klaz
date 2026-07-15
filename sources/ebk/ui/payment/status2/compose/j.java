package ebk.ui.payment.status2.compose;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final i a;
    public final i b;

    public j(i iVar, i iVar2) {
        this.a = iVar;
        this.b = iVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return n.d(this.a, jVar.a) && n.d(this.b, jVar.b);
    }

    public final int hashCode() {
        i iVar = this.a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        i iVar2 = this.b;
        return iHashCode + (iVar2 != null ? iVar2.hashCode() : 0);
    }

    public final String toString() {
        return "TimelineSegments(before=" + this.a + ", after=" + this.b + ")";
    }
}
