package ebk.data.entities.models.payment;

import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r1 implements kotlinx.serialization.internal.b0 {
    public static final r1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r1 r1Var = new r1();
        a = r1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentDisputeStatus", r1Var, 6);
        b1Var.k("escrowEndDate", true);
        b1Var.k("mediationFlowUrl", true);
        b1Var.k("createDisputePossible", true);
        b1Var.k("createDisputeInfoText", true);
        b1Var.k("paymentServiceProviderType", true);
        b1Var.k("disputeCreationEligibility", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = t1.g;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{ebk.data.entities.serializers.d.a, o1Var, kotlinx.serialization.internal.g.a, o1Var, hVarArr[4].getValue(), hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = t1.g;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        Date date = null;
        String strM = null;
        String strM2 = null;
        ebk.ui.payment.dispute.common.models.i iVar = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    date = (Date) aVarB.D(eVar, 0, ebk.data.entities.serializers.d.a, date);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    zX = aVarB.x(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iVar = (ebk.ui.payment.dispute.common.models.i) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), iVar);
                    i |= 16;
                    break;
                case 5:
                    list = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new t1(i, date, strM, zX, strM2, iVar, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t1 t1Var = (t1) obj;
        t1Var.getClass();
        List list = t1Var.f;
        ebk.ui.payment.dispute.common.models.i iVar = t1Var.e;
        String str = t1Var.d;
        boolean z = t1Var.c;
        String str2 = t1Var.b;
        Date date = t1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = t1.g;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(date, new Date())) {
            bVarB.g(eVar, 0, ebk.data.entities.serializers.d.a, date);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 1, str2);
        }
        if (bVarB.q(eVar) || !z) {
            bVarB.z(eVar, 2, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        if (bVarB.q(eVar) || iVar != ebk.ui.payment.dispute.common.models.i.UNKNOWN) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), iVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
