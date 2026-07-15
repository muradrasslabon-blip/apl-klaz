package ebk.ui.my_ads.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends s {
    public final g1 b;

    public p(g1 g1Var) {
        super(true);
        this.b = g1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.b.equals(((p) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "SurveyMonkeyBanner(surveyMonkeyViewState=" + this.b + ")";
    }
}
