package ebk.data.entities.models.payment;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s5 implements kotlinx.serialization.internal.b0 {
    public static final s5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s5 s5Var = new s5();
        a = s5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentSellerInformationResult", s5Var, 2);
        b1Var.k("requirements", true);
        b1Var.k("verificationState", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = u5.c;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = u5.c;
        boolean z = true;
        int i = 0;
        List list = null;
        z6 z6Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                z6Var = (z6) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), z6Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new u5(i, list, z6Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u5 u5Var = (u5) obj;
        u5Var.getClass();
        z6 z6Var = u5Var.b;
        List list = u5Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = u5.c;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || z6Var != z6.UNKNOWN) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), z6Var);
        }
        bVarB.c(eVar);
    }
}
