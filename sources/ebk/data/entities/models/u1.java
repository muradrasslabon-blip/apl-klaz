package ebk.data.entities.models;

import com.amazon.device.ads.DTBAdSize;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u1 implements kotlinx.serialization.internal.b0 {
    public static final u1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u1 u1Var = new u1();
        a = u1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.InterstitialCommunicationPromotion", u1Var, 1);
        b1Var.k(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{z1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        InterstitialPromotion interstitialPromotion = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                interstitialPromotion = (InterstitialPromotion) aVarB.D(eVar, 0, z1.a, interstitialPromotion);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new w1(i, interstitialPromotion);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        w1 w1Var = (w1) obj;
        w1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, z1.a, w1Var.a);
        bVarB.c(eVar);
    }
}
