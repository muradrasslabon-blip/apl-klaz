package ebk.design.compose.components.banner;

import androidx.compose.animation.f1;
import androidx.compose.animation.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public final f1 a;
    public final g1 b;

    public m(f1 f1Var, g1 g1Var) {
        this.a = f1Var;
        this.b = g1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a.equals(mVar.a) && this.b.equals(mVar.b);
    }

    public final int hashCode() {
        return this.b.a.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "KdsBannerMotionSpec(enter=" + this.a + ", exit=" + this.b + ")";
    }
}
