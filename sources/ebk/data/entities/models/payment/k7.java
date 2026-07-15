package ebk.data.entities.models.payment;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k7 implements kotlinx.serialization.internal.b0 {
    public static final k7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k7 k7Var = new k7();
        a = k7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.ShippingOptionsAvailable", k7Var, 4);
        b1Var.k("shippingType", true);
        b1Var.k("options", true);
        b1Var.k("preselected", true);
        b1Var.k("individualShippingOption", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = m7.e;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), kotlinx.serialization.internal.o1.a, r7.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = m7.e;
        boolean z = true;
        int i = 0;
        g6 g6Var = null;
        List list = null;
        String strM = null;
        ShippingProviderIndividual shippingProviderIndividual = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                g6Var = (g6) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), g6Var);
                i |= 1;
            } else if (iN == 1) {
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            } else if (iN == 2) {
                strM = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                shippingProviderIndividual = (ShippingProviderIndividual) aVarB.D(eVar, 3, r7.a, shippingProviderIndividual);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new m7(i, g6Var, list, strM, shippingProviderIndividual);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m7 m7Var = (m7) obj;
        m7Var.getClass();
        ShippingProviderIndividual shippingProviderIndividual = m7Var.d;
        String str = m7Var.c;
        List list = m7Var.b;
        g6 g6Var = m7Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = m7.e;
        if (bVarB.q(eVar) || g6Var != g6.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), g6Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(shippingProviderIndividual, new ShippingProviderIndividual(-1))) {
            bVarB.g(eVar, 3, r7.a, shippingProviderIndividual);
        }
        bVarB.c(eVar);
    }
}
