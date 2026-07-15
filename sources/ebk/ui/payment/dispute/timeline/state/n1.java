package ebk.ui.payment.dispute.timeline.state;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n1 implements kotlinx.serialization.internal.b0 {
    public static final n1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n1 n1Var = new n1();
        a = n1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.payment.dispute.timeline.state.TimelineEventContext.DisputeCreatedSnadSeller", n1Var, 6);
        b1Var.k("type", true);
        b1Var.k("itemPriceInEuroCents", true);
        b1Var.k("discountProposedInEuroCents", true);
        b1Var.k("remainingAmountInEuroCents", true);
        b1Var.k("resolutionOptions", true);
        b1Var.k("responseDeadline", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p1.g;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), o1Var, o1Var, o1Var, hVarArr[4].getValue(), o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p1.g;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.payment.dispute.v1 v1Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        List list = null;
        String strM4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    v1Var = (ebk.data.entities.models.payment.dispute.v1) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    list = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new p1(i, v1Var, strM, strM2, strM3, list, strM4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p1 p1Var = (p1) obj;
        p1Var.getClass();
        String str = p1Var.f;
        List list = p1Var.e;
        String str2 = p1Var.d;
        String str3 = p1Var.c;
        String str4 = p1Var.b;
        ebk.data.entities.models.payment.dispute.v1 v1Var = p1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = p1.g;
        if (bVarB.q(eVar) || v1Var != ebk.data.entities.models.payment.dispute.v1.DISPUTE_CREATED_SNAD_SELLER) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v1Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 1, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 5, str);
        }
        bVarB.c(eVar);
    }
}
