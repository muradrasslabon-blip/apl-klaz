package ebk.data.entities.models;

import com.amazon.device.ads.DTBAdSize;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u3 implements kotlinx.serialization.internal.b0 {
    public static final u3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u3 u3Var = new u3();
        a = u3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.VoucherDisplayOptions", u3Var, 4);
        b1Var.k(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, true);
        b1Var.k("conversation", true);
        b1Var.k("offer", true);
        b1Var.k("buyNow", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        z1 z1Var = z1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(z1Var), io.ktor.utils.io.charsets.b.d(z1Var), io.ktor.utils.io.charsets.b.d(z1Var), io.ktor.utils.io.charsets.b.d(z1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        InterstitialPromotion interstitialPromotion = null;
        InterstitialPromotion interstitialPromotion2 = null;
        InterstitialPromotion interstitialPromotion3 = null;
        InterstitialPromotion interstitialPromotion4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                interstitialPromotion = (InterstitialPromotion) aVarB.A(eVar, 0, z1.a, interstitialPromotion);
                i |= 1;
            } else if (iN == 1) {
                interstitialPromotion2 = (InterstitialPromotion) aVarB.A(eVar, 1, z1.a, interstitialPromotion2);
                i |= 2;
            } else if (iN == 2) {
                interstitialPromotion3 = (InterstitialPromotion) aVarB.A(eVar, 2, z1.a, interstitialPromotion3);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                interstitialPromotion4 = (InterstitialPromotion) aVarB.A(eVar, 3, z1.a, interstitialPromotion4);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new w3(i, interstitialPromotion, interstitialPromotion2, interstitialPromotion3, interstitialPromotion4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        w3 w3Var = (w3) obj;
        w3Var.getClass();
        InterstitialPromotion interstitialPromotion = w3Var.d;
        InterstitialPromotion interstitialPromotion2 = w3Var.c;
        InterstitialPromotion interstitialPromotion3 = w3Var.b;
        InterstitialPromotion interstitialPromotion4 = w3Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || interstitialPromotion4 != null) {
            bVarB.k(eVar, 0, z1.a, interstitialPromotion4);
        }
        if (bVarB.q(eVar) || interstitialPromotion3 != null) {
            bVarB.k(eVar, 1, z1.a, interstitialPromotion3);
        }
        if (bVarB.q(eVar) || interstitialPromotion2 != null) {
            bVarB.k(eVar, 2, z1.a, interstitialPromotion2);
        }
        if (bVarB.q(eVar) || interstitialPromotion != null) {
            bVarB.k(eVar, 3, z1.a, interstitialPromotion);
        }
        bVarB.c(eVar);
    }
}
