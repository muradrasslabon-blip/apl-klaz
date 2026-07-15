package ebk.data.entities.models.promotion;

import androidx.transition.l0;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.promotion.PromotionInterstitialIdentifier", aVar, 3);
        b1Var.k("campaignName", false);
        b1Var.k("onShownInMillis", false);
        b1Var.k("frequencyInSeconds", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        p0 p0Var = p0.a;
        return new kotlinx.serialization.b[]{o1.a, p0Var, p0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        String strM = null;
        long jG = 0;
        long jG2 = 0;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                jG = aVarB.g(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                jG2 = aVarB.g(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new c(i, strM, jG, jG2);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = cVar.a;
        long j = cVar.c;
        bVarB.B(eVar, 0, str);
        bVarB.E(eVar, 1, cVar.b);
        if (bVarB.q(eVar) || j != 86400) {
            bVarB.E(eVar, 2, j);
        }
        bVarB.c(eVar);
    }
}
