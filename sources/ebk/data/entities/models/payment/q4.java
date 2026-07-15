package ebk.data.entities.models.payment;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q4 implements kotlinx.serialization.internal.b0 {
    public static final q4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q4 q4Var = new q4();
        a = q4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentProgressStatus", q4Var, 1);
        b1Var.k("events", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{PaymentProgressStatus.b[0].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = PaymentProgressStatus.b;
        boolean z = true;
        boolean z2 = false;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                z2 = true;
            }
        }
        aVarB.c(eVar);
        PaymentProgressStatus paymentProgressStatus = new PaymentProgressStatus();
        if (z2) {
            paymentProgressStatus.a = list;
            return paymentProgressStatus;
        }
        paymentProgressStatus.a = kotlin.collections.g0.a;
        return paymentProgressStatus;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentProgressStatus paymentProgressStatus = (PaymentProgressStatus) obj;
        paymentProgressStatus.getClass();
        List list = paymentProgressStatus.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = PaymentProgressStatus.b;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
