package ebk.ui.payment.dispute.timeline.composables;

import ebk.ui.payment.dispute.timeline.state.s1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k1 implements m1 {
    public final s1 a;

    public k1(s1 s1Var) {
        this.a = s1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k1) && this.a.equals(((k1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OnStartSurveyClicked(context=" + this.a + ")";
    }
}
