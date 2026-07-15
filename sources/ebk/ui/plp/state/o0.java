package ebk.ui.plp.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 {
    public final int a;
    public final ebk.ui.plp.screens_v2.sections.pro_tiers.f b;

    public o0(int i, ebk.ui.plp.screens_v2.sections.pro_tiers.f fVar) {
        fVar.getClass();
        this.a = i;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.a == o0Var.a && kotlin.jvm.internal.n.d(this.b, o0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ProTrialViewState(scrollPosition=" + this.a + ", trialTierViewState=" + this.b + ")";
    }
}
