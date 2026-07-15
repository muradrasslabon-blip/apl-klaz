package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w3 {
    public static final v3 Companion = new v3();
    public final InterstitialPromotion a;
    public final InterstitialPromotion b;
    public final InterstitialPromotion c;
    public final InterstitialPromotion d;

    public /* synthetic */ w3(int i, InterstitialPromotion interstitialPromotion, InterstitialPromotion interstitialPromotion2, InterstitialPromotion interstitialPromotion3, InterstitialPromotion interstitialPromotion4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = interstitialPromotion;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = interstitialPromotion2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = interstitialPromotion3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = interstitialPromotion4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return kotlin.jvm.internal.n.d(this.a, w3Var.a) && kotlin.jvm.internal.n.d(this.b, w3Var.b) && kotlin.jvm.internal.n.d(this.c, w3Var.c) && kotlin.jvm.internal.n.d(this.d, w3Var.d);
    }

    public final int hashCode() {
        InterstitialPromotion interstitialPromotion = this.a;
        int iHashCode = (interstitialPromotion == null ? 0 : interstitialPromotion.hashCode()) * 31;
        InterstitialPromotion interstitialPromotion2 = this.b;
        int iHashCode2 = (iHashCode + (interstitialPromotion2 == null ? 0 : interstitialPromotion2.hashCode())) * 31;
        InterstitialPromotion interstitialPromotion3 = this.c;
        int iHashCode3 = (iHashCode2 + (interstitialPromotion3 == null ? 0 : interstitialPromotion3.hashCode())) * 31;
        InterstitialPromotion interstitialPromotion4 = this.d;
        return iHashCode3 + (interstitialPromotion4 != null ? interstitialPromotion4.hashCode() : 0);
    }

    public final String toString() {
        return "VoucherDisplayOptions(interstitial=" + this.a + ", conversation=" + this.b + ", offer=" + this.c + ", buyNow=" + this.d + ")";
    }

    public w3(InterstitialPromotion interstitialPromotion, InterstitialPromotion interstitialPromotion2, int i) {
        interstitialPromotion = (i & 1) != 0 ? null : interstitialPromotion;
        interstitialPromotion2 = (i & 2) != 0 ? null : interstitialPromotion2;
        this.a = interstitialPromotion;
        this.b = interstitialPromotion2;
        this.c = null;
        this.d = null;
    }
}
