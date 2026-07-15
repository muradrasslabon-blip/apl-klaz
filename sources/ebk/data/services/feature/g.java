package ebk.data.services.feature;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final ebk.data.entities.models.feature.f a;
    public final Throwable b;

    public g(ebk.data.entities.models.feature.f fVar) {
        this.a = fVar;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && n.d(this.b, gVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Throwable th = this.b;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "FeatureResult(features=" + this.a + ", error=" + this.b + ")";
    }

    public g(ebk.data.entities.models.feature.f fVar, Throwable th) {
        this.a = fVar;
        this.b = th;
    }
}
