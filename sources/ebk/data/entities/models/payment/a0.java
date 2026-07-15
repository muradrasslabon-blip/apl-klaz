package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a0 implements kotlinx.serialization.internal.b0 {
    public static final a0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a0 a0Var = new a0();
        a = a0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.DisputeCreationEligibility", a0Var, 3);
        b1Var.k("disputeType", true);
        b1Var.k("disputeCreationPossible", true);
        b1Var.k("disputeCreationBlockedReason", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{DisputeCreationEligibility.d[0].getValue(), kotlinx.serialization.internal.g.a, kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = DisputeCreationEligibility.d;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        d0 d0Var = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                d0Var = (d0) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), d0Var);
                i |= 1;
            } else if (iN == 1) {
                zX = aVarB.x(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new DisputeCreationEligibility(i, d0Var, zX, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        DisputeCreationEligibility disputeCreationEligibility = (DisputeCreationEligibility) obj;
        disputeCreationEligibility.getClass();
        String str = disputeCreationEligibility.c;
        boolean z = disputeCreationEligibility.b;
        d0 d0Var = disputeCreationEligibility.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = DisputeCreationEligibility.d;
        if (bVarB.q(eVar) || d0Var != d0.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), d0Var);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 1, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        bVarB.c(eVar);
    }
}
