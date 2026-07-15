package ebk.ui.my_ads.state;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e1 {
    public final String a;
    public final List b;

    public e1(String str, kotlin.collections.builders.b bVar) {
        bVar.getClass();
        this.a = str;
        this.b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.a.equals(e1Var.a) && kotlin.jvm.internal.n.d(this.b, e1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return com.adyen.checkout.components.core.internal.data.model.i.e("ProAvailableFeaturesViewState(proFeaturesInfoText=", this.a, ", featureDrawableResourceList=", ")", this.b);
    }
}
