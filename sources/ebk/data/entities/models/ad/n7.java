package ebk.data.entities.models.ad;

import com.adjust.sdk.plugin.AdjustSociomantic;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n7 implements kotlinx.serialization.internal.b0 {
    public static final n7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n7 n7Var = new n7();
        a = n7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.PriceJson", n7Var, 4);
        b1Var.k(AdjustSociomantic.SCMAmount, true);
        b1Var.k("price-type", true);
        b1Var.k("range-amount", true);
        b1Var.k("currency-iso-code", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p7.e;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(s7.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p7.e;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.o4 o4Var = null;
        ebk.data.entities.models.o4 o4Var2 = null;
        u7 u7Var = null;
        ebk.data.entities.models.o4 o4Var3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                i |= 1;
            } else if (iN == 1) {
                o4Var2 = (ebk.data.entities.models.o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var2);
                i |= 2;
            } else if (iN == 2) {
                u7Var = (u7) aVarB.A(eVar, 2, s7.a, u7Var);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                o4Var3 = (ebk.data.entities.models.o4) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), o4Var3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new p7(i, o4Var, o4Var2, u7Var, o4Var3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p7 p7Var = (p7) obj;
        p7Var.getClass();
        ebk.data.entities.models.o4 o4Var = p7Var.d;
        u7 u7Var = p7Var.c;
        ebk.data.entities.models.o4 o4Var2 = p7Var.b;
        ebk.data.entities.models.o4 o4Var3 = p7Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = p7.e;
        if (bVarB.q(eVar) || o4Var3 != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var3);
        }
        if (bVarB.q(eVar) || o4Var2 != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var2);
        }
        if (bVarB.q(eVar) || u7Var != null) {
            bVarB.k(eVar, 2, s7.a, u7Var);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), o4Var);
        }
        bVarB.c(eVar);
    }
}
