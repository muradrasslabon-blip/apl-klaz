package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w1 {
    public static final v1 Companion = new v1();
    public final InterstitialPromotion a;

    public /* synthetic */ w1(int i, InterstitialPromotion interstitialPromotion) {
        if (1 == (i & 1)) {
            this.a = interstitialPromotion;
        } else {
            kotlinx.serialization.internal.z0.j(i, 1, u1.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1) && kotlin.jvm.internal.n.d(this.a, ((w1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InterstitialCommunicationPromotion(interstitial=" + this.a + ")";
    }
}
