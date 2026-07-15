package ebk.ui.payment.dispute.timeline.composables;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements m1 {
    public final kotlinx.collections.immutable.b a;
    public final int b;

    public r0(int i, kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.n.d(this.a, r0Var.a) && this.b == r0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnDisputeImageClicked(imageUris=" + this.a + ", initialIndex=" + this.b + ")";
    }
}
