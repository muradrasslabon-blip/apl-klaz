package ebk.data.entities.models.payment.dispute;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements kotlinx.serialization.internal.b0 {
    public static final f a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f fVar = new f();
        a = fVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.AspResolutionOptionsResponse", fVar, 3);
        b1Var.k("itemPriceInEuroCents", true);
        b1Var.k("options", true);
        b1Var.k("discountPercentages", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = h.d;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.j0.a, hVarArr[1].getValue(), hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = h.d;
        boolean z = true;
        int i = 0;
        int iK = 0;
        List list = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list2 = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new h(i, iK, list, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        List list = hVar.c;
        List list2 = hVar.b;
        int i = hVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = h.d;
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
