package ebk.ui.plp.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends h0 {
    public final o0 a;
    public final g b;
    public final ebk.ui.plp.screens_v2.state.a c;

    public b0(o0 o0Var, g gVar, ebk.ui.plp.screens_v2.state.a aVar) {
        this.a = o0Var;
        this.b = gVar;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.a.equals(b0Var.a) && kotlin.jvm.internal.n.d(this.b, b0Var.b) && kotlin.jvm.internal.n.d(this.c, b0Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        g gVar = this.b;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        ebk.ui.plp.screens_v2.state.a aVar = this.c;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "ProTrial(proTrialViewState=" + this.a + ", proFeatureBottomSheetViewState=" + this.b + ", categoryInfoBottomSheet=" + this.c + ")";
    }
}
