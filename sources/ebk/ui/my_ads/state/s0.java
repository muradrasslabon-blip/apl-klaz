package ebk.ui.my_ads.state;

import ebk.ui.cont_features.ContinuousFeatureType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends c1 {
    public final String a;
    public final ContinuousFeatureType b;

    public s0(String str, ContinuousFeatureType continuousFeatureType) {
        str.getClass();
        continuousFeatureType.getClass();
        this.a = str;
        this.b = continuousFeatureType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return kotlin.jvm.internal.n.d(this.a, s0Var.a) && this.b == s0Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowManageContFeatureAdsBottomSheet(userAccountType=" + this.a + ", featureType=" + this.b + ")";
    }
}
