package ebk.data.entities.responses.postAdSuggestion;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements kotlinx.serialization.internal.b0 {
    public static final j0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        b1 b1Var = new b1("ebk.data.entities.responses.postAdSuggestion.PriceSuggestionResponse", j0Var, 2);
        b1Var.k("minimumPrice", true);
        b1Var.k("maximumPrice", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK2 = aVarB.k(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        l0 l0Var = new l0();
        if ((i & 1) == 0) {
            l0Var.a = 0;
        } else {
            l0Var.a = iK;
        }
        if ((i & 2) == 0) {
            l0Var.b = 0;
            return l0Var;
        }
        l0Var.b = iK2;
        return l0Var;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l0 l0Var = (l0) obj;
        l0Var.getClass();
        int i = l0Var.b;
        int i2 = l0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(0, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(1, i, eVar);
        }
        bVarB.c(eVar);
    }
}
